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
