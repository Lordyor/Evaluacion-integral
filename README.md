# Sistema Inteligente de Rutas y Recomendación para Campus Universitario

**Curso:** Algoritmo y Estructura de Datos Basados en Inteligencia Artificial · **Código:** 30710 · **Evaluación:** Evaluación Integral Final

## Integrantes

| Integrante | Responsabilidad |
|---|---|
| Cesar Augusto Chavero Mejias | Actividad 5 |
| Jorge Gabriel Zuñiga Soto | [Actividad 2, 3, y 4] |
| Roy Orlando Granados Aguilar | [Actividad 6] |
| Imanol Humberto Ponce de León Portal | [Actividad 1] |
| Josept Mattias Yalan Lara | Actividad 7 (árbol de decisión) y Actividad 8 (integración final) |

## Descripción del problema

En campus amplios y con mucha afluencia, los estudiantes tienen dificultades para ubicarse entre pabellones, laboratorios y zonas de estudio, y no saben qué espacios están disponibles. El proyecto propone un sistema que **recibe solicitudes en orden de llegada, calcula la ruta más conveniente entre dos puntos, recomienda el espacio más adecuado según la actividad del usuario y guarda un historial para retroceder**.

## Actividad 1: Planteamiento del Problema y Modelado Inicial

### 1. Definición del Problema y Contexto
En campus universitarios amplios y con alta afluencia estudiantil (especialmente durante las primeras semanas de clase o periodos de exámenes), los estudiantes, docentes y visitantes enfrentan dificultades para ubicarse rápidamente entre pabellones, laboratorios, oficinas administrativas y zonas de estudio. Además, la falta de información en tiempo real sobre disponibilidad de espacios o rutas accesibles genera pérdida de tiempo y congestión en pasillos y áreas comunes.

El presente proyecto plantea el desarrollo de un **Sistema Inteligente de Rutas y Recomendación para Campus Universitario**, diseñado para guiar a los usuarios mediante rutas óptimas entre instalaciones, gestionar solicitudes de atención o reserva de espacios, y recomendar ambientes ideales según sus necesidades académicas.

---

### 2. Especificación del Sistema

#### Datos de Entrada
* **Mapa del campus:** Nodos (pabellones, aulas, biblioteca, laboratorios, cafetería, tópicos y accesos) junto con la matriz de tiempos de caminata o distancias (en metros/minutos) entre ellos.
* **Catálogo de sectores/pabellones:** Arreglo fijo con los bloques principales del campus y su capacidad o conteo de afluencia.
* **Datos de consulta del usuario:** Punto de origen actual, destino deseado, perfil de actividad (estudio individual, trabajo grupal, trámite, laboratorio) y requerimiento de accesibilidad (rampa/ascensor).
* **Espacios y salas disponibles:** Registro dinámico de salas de estudio, cubículos o laboratorios habilitados en el horario actual.

#### Procesos Principales
1. **Recepción y encolamiento de solicitudes:** Gestión de consultas de orientación o turnos de reserva de cubículos respetando el orden estricto de llegada (FIFO).
2. **Cálculo de ruta óptima:** Búsqueda del recorrido más corto o rápido entre dos puntos del campus sobre el grafo de pasillos, escaleras y rampas.
3. **Motor de recomendación inteligente:** Evaluación de reglas de decisión para sugerir el espacio más adecuado (ej. sala silenciosa en biblioteca, mesa colaborativa, laboratorio libre) según el objetivo del estudiante y la ocupación actual.
4. **Control de navegación y trazabilidad:** Ordenamiento de ambientes recomendados por cercanía/disponibilidad y registro de historial de búsqueda para retroceder pasos (deshacer última ruta o filtro).

#### Restricciones
* Los desplazamientos deben calcularse únicamente sobre tramos peatonales habilitados y conectados dentro del campus.
* Si el usuario requiere accesibilidad reducida, el sistema debe restringir tramos con escaleras y priorizar rampas o ascensores.
* La estructura física de pabellones principales del campus es fija durante la ejecución del sistema.
* No se pueden asignar espacios ni procesar turnos si la cola de solicitudes está vacía o si no hay ambientes disponibles en el bloque horario.

#### Salida Esperada
* **Ruta peatonal detallada:** Secuencia ordenada de puntos de referencia desde el origen hasta el destino junto con el tiempo estimado de caminata.
* **Recomendación de ambiente:** Sugerencia personalizada del espacio ideal disponible (pabellón, piso y tipo de sala) acorde a la actividad del usuario.
* **Reportes y métricas:** Listado ordenado de espacios por cercanía o disponibilidad y estado actualizado de la cola de atención y afluencia por pabellón.

---

### 3. Justificación de Estructuras Lineales Estáticas (Arreglos y Matrices)

Para el modelado estructural base del campus se emplean estructuras lineales estáticas por las siguientes razones técnicas:

| Estructura | Información Gestionada | Pertinencia Técnica |
| :--- | :--- | :--- |
| **Arreglo (Vector)** | Catálogo fijo de **pabellones o zonas del campus** (ej. `["Pabellón A", "Pabellón B", "Biblioteca", "Laboratorios", "Administración"]`) y **contadores de visitas por zona**. | Dado que los bloques arquitectónicos principales del campus son fijos y conocidos, el arreglo permite acceso directo en tiempo constante $O(1)$ mediante índices numéricos, facilitando el registro de afluencia y consultas rápidas sin consumo innecesario de memoria dinámica. |
| **Matriz ($N \times N$)** | **Matriz de adyacencia / costos** con los tiempos estimados de caminata (en segundos o minutos) entre los $N$ puntos clave del campus. | Modela de forma exacta la conectividad directa entre todos los pares de nodos $(i, j)$ del recinto. Permite validar en tiempo $O(1)$ si existe un pasillo o conexión directa entre dos instalaciones y obtener su peso, sirviendo como base para los algoritmos de búsqueda de rutas. |

## Actividad 2: Estructuras lineales estáticas

### 1. Uso de un vector: almacenamiento y búsqueda de instalaciones
Se utilizará un vector de tipo String para almacenar los nombres de las instalaciones del campus.

Las operaciones que se implementarán serán:
- Almacenar las instalaciones.
- Recorrer el vector y mostrar sus elementos.
- Buscar una instalación por su nombre.
- Ordenar alfabéticamente las instalaciones mediante el método de burbuja.

### 2. Uso de una matriz: representación y análisis de distancias
Se utilizará una matriz bidimensional de tipo int para representar las conexiones entre las instalaciones del campus.

Cada fila y columna representa una instalación. Los valores indican la distancia en metros entre dos lugares.
- 0: representa la misma instalación.
- Un número positivo: representa la distancia entre dos instalaciones conectadas.
- -1: indica que no existe una conexión directa.

### 3. Resultado
La implementación de vectores y matrices permite organizar y procesar la información necesaria para el Sistema Inteligente de Rutas y Recomendación para un Campus Universitario.

El vector facilita el almacenamiento, búsqueda y ordenamiento de las instalaciones, mientras que la matriz permite representar las distancias y conexiones existentes entre ellas.

Ambas estructuras constituyen la base para implementar posteriormente un grafo y aplicar algoritmos como BFS, DFS, Dijkstra y A*, con el objetivo de encontrar rutas convenientes dentro del campus.

## Actividad 3: Estructuras lineales y dinámicas

### 1. Aplicación de la lista enlazada
La lista almacenará los recorridos que los estudiantes consultan dentro del campus.

Cada recorrido tendrá:
- Identificador de la ruta.
- Ubicación de origen.
- Ubicación de destino.
- Distancia total en metros.

| ID | Origen      | Destino      | Distancia |
|----|-------------|--------------|-----------|
| 1  | Aula        | Biblioteca   | 80 m      |
| 2  | Biblioteca  | Laboratorio  | 100 m     |
| 3  | Cafetería   | Auditorio    | 130 m     |

### 2. Operaciones implementadas
Se desarrollarán cuatro operaciones principales:
1. Inserción: agregar nuevos recorridos a la lista.
2. Recorrido: mostrar todos los recorridos registrados.
3. Búsqueda: localizar una ruta mediante su identificador.
4. Eliminación: retirar un recorrido mediante su identificador.

### 3. Resultado
La implementación de listas enlazadas simples permite administrar dinámicamente los recorridos registrados en el Sistema Inteligente de Rutas y Recomendación para un Campus Universitario.
Mediante las operaciones de inserción, recorrido, búsqueda y eliminación, se demuestra cómo esta estructura facilita la gestión de información que puede cambiar constantemente.
Además, complementa las estructuras utilizadas anteriormente: los vectores almacenan las instalaciones, las matrices representan las distancias y las listas enlazadas administran los recorridos registrados.

## Actividad 4: Estructuras LIFO y FIFO

### 1. Implementación de una pila (LIFO)
Situación: un estudiante está recorriendo el campus y desea regresar a sus ubicaciones anteriores.
La pila almacenará las ubicaciones visitadas. Si el estudiante desea retroceder, el sistema recuperará primero la última ubicación registrada.

Operaciones implementadas:
- push(): registrar una ubicación.
- pop(): retirar y recuperar la última ubicación.
- peek(): consultar la última ubicación sin eliminarla.
- mostrar(): visualizar el historial de ubicaciones.

### 2. Implementación de una cola (FIFO)
Situación: varios estudiantes solicitan recomendaciones de rutas dentro del campus. El sistema debe procesar las solicitudes respetando el orden de llegada.
La cola almacenará las solicitudes pendientes hasta que el sistema las procese.

Operaciones implementadas:
- offer(): agregar una solicitud al final de la cola.
- poll(): retirar y procesar la primera solicitud.
- peek(): consultar la siguiente solicitud sin retirarla.
- mostrar(): visualizar las solicitudes pendientes.

### 3. Diferencias

| Característica | Pila (LIFO)                          | Cola (FIFO)                                     |
|----------------|--------------------------------------|-------------------------------------------------|
| Funcionamiento | Último en entrar, primero en salir.  | Primero en entrar, primero en salir.            |
| Aplicación     | Historial de ubicaciones.            | Solicitudes de rutas.                           |
| Inserción      | `push()`                             | `offer()`                                       |
| Eliminación    | `pop()`                              | `poll()`                                        |
| Consulta       | `peek()`                             | `peek()`                                        |
| Ejemplo        | Retroceder al lugar anterior.        | Atender primero al estudiante que llegó antes.  |

### 4. Resultado
La implementación de las estructuras LIFO y FIFO permite incorporar nuevas funcionalidades al Sistema Inteligente de Rutas y Recomendación para un Campus Universitario.
La pila facilita la navegación mediante el historial de ubicaciones y la posibilidad de retroceder a lugares anteriores. Por otro lado, la cola permite organizar y procesar las solicitudes de los estudiantes respetando el orden de llegada.

## Actividad 5: Recursividad y ordenamiento recursivo

### 1. Operación recursiva vinculada al problema: cálculo de distancia total de un recorrido peatonal
**Contexto:** Cuando un estudiante consulta una ruta compuesta por varios tramos consecutivos dentro del campus (por ejemplo, `Aula -> Biblioteca -> Laboratorio -> Cafetería`), el sistema necesita sumar la distancia en metros de cada tramo para mostrar el recorrido total.

**Funcionamiento:**
* **Caso base:** Cuando el índice alcanza el final del arreglo de tramos (`indice == tramos.length`), ya no quedan tramos por sumar y la función devuelve `0`.
* **Llamada recursiva:** Suma la distancia del tramo en la posición `indice` con el resultado de llamarse a sí misma pasando `indice + 1`, reduciendo el problema en un tramo por llamada hasta llegar al caso base.

### 2. Algoritmo recursivo de ordenamiento: Merge Sort sobre distancias de rutas
**Contexto:** El sistema evalúa distintas rutas candidatas entre instalaciones del campus (con sus distancias en metros) y necesita ordenarlas de menor a mayor para priorizar primero las más cortas para el usuario.

**Funcionamiento:**
* **Caso base:** Si el segmento del arreglo tiene `0` o `1` elemento (`inicio >= fin`), ya está ordenado y la recursión se detiene.
* **Llamada recursiva:** Calcula el punto medio (`medio = inicio + (fin - inicio) / 2`), llama recursivamente a `ordenarPorDistancia` sobre la mitad izquierda (`inicio` a `medio`) y sobre la mitad derecha (`medio + 1` a `fin`), y luego une ambas mitades ya ordenadas mediante `mezclar`.

### 3. Justificación técnica y eficiencia
* **Operación recursiva:** Tiene complejidad temporal $O(n)$ y espacial $O(n)$ por la pila de llamadas, siendo adecuada para recorrer de forma directa la secuencia de tramos de una ruta.
* **Merge Sort:** Frente al ordenamiento por burbuja de complejidad cuadrática $O(n^2)$ usado en la Actividad 2, Merge Sort mantiene $O(n \log n)$ mediante *divide y vencerás* al ordenar varias rutas o tiempos de caminata.
Ambas estructuras demuestran cómo diferentes métodos de organización de datos pueden solucionar necesidades específicas dentro de un mismo sistema.

## Actividad 6: Grafos y búsqueda
Se elige el DFS porque se busca el calcular el tiempo que tomaria llegar desde la entrada hasta todas las zonas del campus, y para lograr esto se tienen que recorrer todos los nodos y así poder hacer un cálculo de tiempo estimado. Acerca de la lógica, primero partiria desde el nodo a, la entrada, y el más cercano a este es el nodo b, el salón 1, los más cercanos a este último son el e, la psicina, el d, Salon 3, y el c, el salón 2. Así sucecivamente hasta llegar a todas las áreas y calcular el tiempo que toma en llegar a cada una.

```mermaid

flowchart TD
    a((a)) <--> b((b))
    e((e)) <--> b((b))
    b((b)) <--> c((c))
    b((b)) <--> d((d))
    b((b)) <--> g((g))
    c((c)) <--> g((g))
    g((g)) <--> d((d))
    g((g)) <--> f((f))
```
    
La útilidad de este algortimo seria la de calcular cuanto tiempo tomaria a un estdiante nuevo o que solo necesita saber el tiempo que le tomaria moverse por el campus.


## Actividad 7: Árbol de decisión basado en IA básica

### 1. Estructura de decisión utilizada

El motor de recomendación inteligente (proceso 3 del sistema) usa un **árbol binario de decisión**. Cada **nodo interno** es una pregunta con respuesta Sí/No sobre los datos de la consulta del usuario (perfil de actividad y disponibilidad de espacios). Cada **hoja** es una recomendación final.

Datos de entrada de cada consulta: perfil (`individual`, `grupal`, `tramite`, `laboratorio`), ocupación actual de la Biblioteca (%), disponibilidad de cubículo grupal y disponibilidad de laboratorio.

```mermaid
flowchart TD
    A{"¿El perfil es trámite?"} -- Sí --> R1["Oficinas administrativas<br/>(Administración, piso 1)"]
    A -- No --> B{"¿El perfil es laboratorio?"}
    B -- Sí --> C{"¿Hay laboratorio libre?"}
    C -- Sí --> R2["Laboratorio libre"]
    C -- No --> R3["Cola de espera del laboratorio"]
    B -- No --> D{"¿El perfil es trabajo grupal?"}
    D -- Sí --> E{"¿Hay cubículo grupal disponible?"}
    E -- Sí --> R4["Cubículo grupal<br/>(Biblioteca, piso 2)"]
    E -- No --> R5["Mesa colaborativa<br/>(Cafetería)"]
    D -- No --> F{"¿Ocupación de la Biblioteca < 80%?"}
    F -- Sí --> R6["Sala silenciosa<br/>(Biblioteca, piso 3)"]
    F -- No --> R7["Aula libre<br/>(Pabellón A, piso 1)"]
```

### 2. Implementación (Java)

El árbol se construye con la clase `NodoDecision` (pregunta o recomendación, con hijos `si` y `no`). La decisión se obtiene recorriendo el árbol desde la raíz hasta una hoja de forma **recursiva**:

```java
static String recomendar(NodoDecision nodo, Consulta c) {
    if (nodo.esHoja()) {                       // caso base: hoja = decisión final
        return nodo.texto;
    }
    boolean respuesta = nodo.condicion.test(c);
    return recomendar(respuesta ? nodo.si : nodo.no, c);   // llamada recursiva
}
```

Código completo: [`ArbolRecomendacion.java`](ArbolRecomendacion.java).

### 3. Ejemplo de ejecución

| Consulta | Camino recorrido | Decisión producida |
|---|---|---|
| Estudio individual, Biblioteca al 60% | trámite? No → laboratorio? No → grupal? No → ocupación < 80%? Sí | **Sala silenciosa** (Biblioteca, piso 3) |
| Estudio individual, Biblioteca al 90% | trámite? No → laboratorio? No → grupal? No → ocupación < 80%? No | **Aula libre** (Pabellón A) |
| Trabajo grupal, sin cubículo libre | trámite? No → laboratorio? No → grupal? Sí → cubículo? No | **Mesa colaborativa** (Cafetería) |
| Laboratorio, hay uno libre | trámite? No → laboratorio? Sí → libre? Sí | **Laboratorio libre** |
| Trámite | trámite? Sí | **Oficinas administrativas** |

### 4. Relación con la IA básica y decisión que produce

- **Relación con la IA básica:** los árboles de decisión son un modelo clásico de IA para **clasificar y recomendar**: el sistema evalúa atributos de entrada y llega a una conclusión mediante reglas. Aquí las reglas están definidas por el equipo (IA basada en reglas o sistema experto simple). En un sistema real, el mismo árbol podría **aprenderse a partir de datos** de uso (por ejemplo, con el algoritmo ID3), manteniendo la misma estructura.
- **Decisión que produce dentro del sistema:** el espacio recomendado (pabellón, piso y tipo de sala) para cada solicitud. La solicitud se toma de la **cola FIFO** (Actividad 4), y el destino recomendado alimenta el cálculo de la **ruta óptima** sobre el grafo (Actividad 6).
- **Eficiencia:** cada consulta recorre un solo camino de la raíz a una hoja, con costo O(h), donde h es la altura del árbol (aquí, 4 preguntas como máximo).
- **Por qué un árbol:** la decisión se toma como una secuencia de preguntas con respuestas excluyentes, y el árbol permite ver exactamente qué reglas llevaron a cada recomendación, lo que facilita justificarla.

## Actividad 8: Integración final y sustentación

### 1. Flujo integrado del sistema

```mermaid
flowchart LR
    S["Solicitud del usuario"] --> Q["Cola FIFO<br/>(orden de llegada)"]
    Q --> T["Árbol de decisión<br/>(espacio recomendado)"]
    T --> G["Grafo + búsqueda<br/>(ruta óptima)"]
    M["Matriz de distancias"] --> G
    G --> MS["Merge Sort<br/>(rutas por distancia)"]
    MS --> R["Respuesta: ruta y espacio"]
    R --> P["Pila LIFO<br/>(historial para retroceder)"]
    R --> L["Lista enlazada<br/>(recorridos registrados)"]
```

### 2. Explicación técnica y decisiones del equipo

- **Vector y matriz:** el catálogo de pabellones es fijo, por lo que un arreglo da acceso directo O(1); la matriz de distancias representa las conexiones entre todos los pares de lugares y sirve de base para el grafo.
- **Lista enlazada:** el número de recorridos registrados cambia constantemente, así que una estructura dinámica evita fijar un tamaño máximo.
- **Pila y cola:** la pila se usa donde importa lo más reciente (retroceder); la cola donde importa el orden de llegada (atender solicitudes con equidad). Intercambiarlas rompería ambos comportamientos.
- **Recursividad y Merge Sort:** Merge Sort ordena las rutas en O(n log n), frente al ordenamiento por burbuja O(n²) de la Actividad 2.
- **Grafo y búsqueda:** el campus se modela como grafo ponderado para calcular la ruta más conveniente.
- **Árbol de decisión:** aporta la parte de IA básica: transforma el perfil del usuario y la disponibilidad en una recomendación explicable.

### 3. Sustentación y video

El video en YouTube se realizó con las cámaras prendidas de los integrantes que exponen y explica el problema elegido, las estructuras utilizadas, cómo se resolvió la propuesta, por qué se llegó a esa solución y las decisiones técnicas del equipo. El enlace está en la sección **Video de exposición** al inicio de este README.

| Integrante | Parte expuesta en el video |
|---|---|
| [Nombre] | [Actividad(es)] |
| Josept Mattias Yalan Lara | Actividad 7 y cierre de la integración |

Lin del video: https://www.youtube.com/watch?v=LV34BrH62gw
