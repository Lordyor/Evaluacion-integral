import java.util.function.Predicate;

/** Consulta del usuario: datos de entrada del motor de recomendación. */
class Consulta {
    String perfil;              // "individual", "grupal", "tramite", "laboratorio"
    boolean requiereAccesibilidad;
    int ocupacionBiblioteca;    // porcentaje 0-100
    boolean cubiculoGrupalLibre;
    boolean laboratorioLibre;

    Consulta(String perfil, boolean requiereAccesibilidad, int ocupacionBiblioteca,
             boolean cubiculoGrupalLibre, boolean laboratorioLibre) {
        this.perfil = perfil;
        this.requiereAccesibilidad = requiereAccesibilidad;
        this.ocupacionBiblioteca = ocupacionBiblioteca;
        this.cubiculoGrupalLibre = cubiculoGrupalLibre;
        this.laboratorioLibre = laboratorioLibre;
    }
}

/** Nodo de un árbol binario de decisión: pregunta (interno) o recomendación (hoja). */
class NodoDecision {
    String texto;                       // pregunta o recomendación
    Predicate<Consulta> condicion;      // null si es hoja
    NodoDecision si, no;

    // Nodo interno (pregunta)
    NodoDecision(String pregunta, Predicate<Consulta> condicion, NodoDecision si, NodoDecision no) {
        this.texto = pregunta;
        this.condicion = condicion;
        this.si = si;
        this.no = no;
    }

    // Hoja (decisión final)
    NodoDecision(String recomendacion) {
        this.texto = recomendacion;
    }

    boolean esHoja() {
        return condicion == null;
    }
}

public class ArbolRecomendacion {

    /** Recorre el árbol desde la raíz hasta una hoja evaluando cada pregunta. O(h). */
    static String recomendar(NodoDecision nodo, Consulta c) {
        if (nodo.esHoja()) {                       // caso base: hoja = decisión
            return nodo.texto;
        }
        boolean respuesta = nodo.condicion.test(c);
        System.out.println("  ¿" + nodo.texto + "? -> " + (respuesta ? "Sí" : "No"));
        return recomendar(respuesta ? nodo.si : nodo.no, c);   // llamada recursiva
    }

    static NodoDecision construirArbol() {
        NodoDecision tramite = new NodoDecision("Oficinas administrativas (Pabellón Administración, piso 1)");

        NodoDecision labLibre = new NodoDecision("Laboratorio libre (Pabellón de Laboratorios)");
        NodoDecision labOcupado = new NodoDecision("Laboratorio ocupado: ingresar a la cola de espera");
        NodoDecision laboratorio = new NodoDecision("hay un laboratorio libre", c -> c.laboratorioLibre, labLibre, labOcupado);

        NodoDecision cubiculo = new NodoDecision("Cubículo grupal (Biblioteca, piso 2)");
        NodoDecision mesa = new NodoDecision("Mesa colaborativa (Cafetería)");
        NodoDecision grupal = new NodoDecision("hay cubículo grupal disponible", c -> c.cubiculoGrupalLibre, cubiculo, mesa);

        NodoDecision salaSilenciosa = new NodoDecision("Sala silenciosa (Biblioteca, piso 3)");
        NodoDecision aulaLibre = new NodoDecision("Aula libre (Pabellón A, piso 1)");
        NodoDecision individual = new NodoDecision("la ocupación de la Biblioteca es menor al 80%",
                c -> c.ocupacionBiblioteca < 80, salaSilenciosa, aulaLibre);

        NodoDecision esGrupal = new NodoDecision("el perfil es trabajo grupal",
                c -> c.perfil.equals("grupal"), grupal, individual);
        NodoDecision esLab = new NodoDecision("el perfil es laboratorio",
                c -> c.perfil.equals("laboratorio"), laboratorio, esGrupal);
        return new NodoDecision("el perfil es trámite",
                c -> c.perfil.equals("tramite"), tramite, esLab);
    }

    public static void main(String[] args) {
        NodoDecision raiz = construirArbol();

        Consulta[] casos = {
            new Consulta("individual", false, 60, false, false),
            new Consulta("individual", true, 90, false, false),
            new Consulta("grupal", false, 50, false, false),
            new Consulta("laboratorio", false, 50, false, true),
            new Consulta("tramite", false, 50, false, false)
        };

        for (int i = 0; i < casos.length; i++) {
            System.out.println("Consulta " + (i + 1) + " (perfil: " + casos[i].perfil + ")");
            String r = recomendar(raiz, casos[i]);
            System.out.println("  => Recomendación: " + r + "\n");
        }
    }
}
