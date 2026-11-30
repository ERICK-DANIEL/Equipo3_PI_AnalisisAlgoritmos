# Equipo 3 — Proyecto integrador de Análisis de Algoritmos

Sistema de registro, ordenamiento y búsqueda de estudiantes. Compara seis algoritmos de ordenamiento con datos aleatorios, ordenados e inversos.

## Integrantes

- Carlos de Jesús Miranda Becerra — matrícula pendiente
- María Montserrat Maldonado Barrientos — matrícula pendiente
- Ethan Yael Sarricolea Cortés — matrícula pendiente
- Erick Daniel Martínez Martínez — matrícula pendiente
- Enrique Vidó Villalvazo — matrícula pendiente

## Ejecución

Requiere JDK 17 o posterior (probado con Java 21). Desde la raíz del proyecto:

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Experimento final sin menú:

```powershell
java -cp out Main --experimento
```

La opción 11 ejecuta las 54 pruebas. El CSV `docs/resultados.csv` se reemplaza al ejecutar un experimento. Cada algoritmo recibe una copia de los mismos datos para cada caso. Se usa semilla 42 y calentamiento previo de la JVM; se mide una ejecución por combinación, sin incluir generación, copia ni validación.

## Métricas

- Comparaciones: comparaciones entre claves (nombres), ignorando mayúsculas.
- Intercambios: permutas entre dos posiciones distintas; no se cuentan auto-intercambios.
- Escrituras: asignaciones a posiciones de la lista o arreglo auxiliar, incluyendo los desplazamientos y las dos escrituras de cada intercambio. Merge e Insertion no permutan directamente, por eso sus intercambios son cero.
- Tiempo: milisegundos mediante `System.nanoTime()`.
- Estado: OK si termina y queda ordenado; StackOverflowError si Quick Sort agota la pila (sus métricas son parciales, no equivalen a una ordenación completa).

## Pendientes de entrega

Completar matrículas, ejecutar las pruebas finales en el equipo que se documentará, elaborar gráficas y reporte PDF, y publicar el repositorio con commits propios de cada integrante.
