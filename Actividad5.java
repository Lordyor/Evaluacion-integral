public class RecursividadCampus {

    public static int calcularDistanciaRuta(int[] tramos, int indice) {
        if (indice == tramos.length) {
            return 0;
        }
        return tramos[indice] + calcularDistanciaRuta(tramos, indice + 1);
    }

    public static void ordenarPorDistancia(int[] distancias, int inicio, int fin) {
        if (inicio >= fin) {
            return;
        }

        int medio = inicio + (fin - inicio) / 2;

        ordenarPorDistancia(distancias, inicio, medio);
        ordenarPorDistancia(distancias, medio + 1, fin);

        mezclar(distancias, inicio, medio, fin);
    }

    private static void mezclar(int[] distancias, int inicio, int medio, int fin) {
        int tamIzq = medio - inicio + 1;
        int tamDer = fin - medio;

        int[] izquierda = new int[tamIzq];
        int[] derecha = new int[tamDer];

        for (int i = 0; i < tamIzq; i++) {
            izquierda[i] = distancias[inicio + i];
        }
        for (int j = 0; j < tamDer; j++) {
            derecha[j] = distancias[medio + 1 + j];
        }

        int i = 0, j = 0, k = inicio;
        while (i < tamIzq && j < tamDer) {
            if (izquierda[i] <= derecha[j]) {
                distancias[k++] = izquierda[i++];
            } else {
                distancias[k++] = derecha[j++];
            }
        }

        while (i < tamIzq) {
            distancias[k++] = izquierda[i++];
        }
        while (j < tamDer) {
            distancias[k++] = derecha[j++];
        }
    }

    public static void main(String[] args) {
        int[] tramos = {80, 100, 130};
        int distanciaTotal = calcularDistanciaRuta(tramos, 0);
        System.out.println("Distancia total del recorrido: " + distanciaTotal + " m");

        int[] distanciasRutas = {310, 130, 80, 220, 100};
        ordenarPorDistancia(distanciasRutas, 0, distanciasRutas.length - 1);

        System.out.print("Rutas ordenadas por distancia (menor a mayor): ");
        for (int distancia : distanciasRutas) {
            System.out.print(distancia + " m  ");
        }
        System.out.println();
    }
}
