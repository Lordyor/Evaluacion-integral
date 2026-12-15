## Actividad 1: Planteamiento del Problema y Modelado Inicial

### 1. Definición del Problema y Contexto
En entornos urbanos con alta densidad comercial, los servicios de entrega a domicilio (*delivery*) enfrentan demoras críticas debido a la asignación ineficiente de repartidores, el cálculo estático de rutas sin considerar tiempos de traslado entre zonas y la falta de recomendaciones inteligentes sobre el tipo de transporte adecuado según las características del pedido.

El presente proyecto plantea el desarrollo de un **Sistema Inteligente de Rutas y Recomendación para Delivery**, capaz de gestionar zonas de cobertura, calcular rutas óptimas entre puntos de distribución y recomendar decisiones operativas de despacho de manera automatizada e integrada.

---

### 2. Especificación del Sistema

#### Datos de Entrada
* **Red geográfica:** Nodos (locales comerciales, intersecciones y puntos de entrega) y matriz de tiempos/distancias entre ellos.
* **Catálogo de zonas:** Arreglo fijo con los sectores o distritos de cobertura operativa.
* **Datos del pedido:** Identificador, punto de origen, punto de destino, peso/fragilidad del paquete y franja horaria (normal o hora punta).
* **Flota de repartidores:** Registro dinámico de repartidores activos en turno, ubicación actual y disponibilidad.

#### Procesos Principales
1. **Recepción y encolamiento:** Registro de pedidos entrantes respetando el orden estricto de llegada (FIFO).
2. **Cálculo de ruta óptima:** Búsqueda del camino de menor costo temporal entre el local y el cliente sobre la red de calles.
3. **Motor de recomendación:** Evaluación de reglas de decisión para sugerir el vehículo óptimo (bicicleta, moto o auto) o locales alternativos ante saturación.
4. **Gestión de flota y trazabilidad:** Asignación de repartidores activos, ordenamiento de opciones por tiempo estimado y control de historial de cambios (deshacer modificaciones).

#### Restricciones
* Los pedidos deben despacharse considerando únicamente aristas (calles) válidas y habilitadas en la red.
* Un repartidor solo puede atender un pedido activo a la vez hasta completar su entrega.
* Las zonas de cobertura y el número base de nodos principales de la ciudad son fijos durante la ejecución del turno.
* No se pueden procesar despachos si la cola de pedidos está vacía o si no existen repartidores disponibles.

#### Salida Esperada
* **Ruta óptima detallada:** Secuencia ordenada de nodos desde el origen hasta el destino junto con el tiempo total estimado de entrega.
* **Recomendación operativa:** Modalidad de transporte sugerida según las condiciones del pedido y el tráfico.
* **Reportes y métricas:** Listado ordenado de tiempos de entrega por zona y estado actualizado de la cola de atención y flota disponible.

---

### 3. Justificación de Estructuras Lineales Estáticas (Arreglos y Matrices)

Para el modelado base del entorno operativo se emplean estructuras estáticas por las siguientes razones técnicas:

| Estructura | Información Gestionada | Pertinencia Técnica |
| :--- | :--- | :--- |
| **Arreglo (Vector)** | Catálogo de **zonas de cobertura** (ej. `["Centro", "Norte", "Sur", "Este", "Oeste"]`) y **contadores de pedidos por zona**. | Al tratarse de un conjunto fijo y conocido de sectores geográficos, el arreglo permite acceso directo en tiempo constante $O(1)$ mediante índices numéricos, facilitando el conteo acumulado y la consolidación de métricas sin sobrecarga de memoria dinámica. |
| **Matriz ($N \times N$)** | **Matriz de adyacencia / costos** con los tiempos base de traslado (en minutos) entre los $N$ nodos principales del mapa. | Representa de forma directa e intuitiva la conectividad entre todos los pares de puntos $(i, j)$. Permite verificar si existe conexión directa y obtener el peso de una calle en tiempo $O(1)$, sirviendo como base estructural para los recorridos y cálculos de rutas posteriores. |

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
Ambas estructuras demuestran cómo diferentes métodos de organización de datos pueden solucionar necesidades específicas dentro de un mismo sistema.

