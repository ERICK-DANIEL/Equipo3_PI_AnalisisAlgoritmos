public class Metricas {
    long comparaciones, intercambios, escrituras;
    double tiempoMs;
    String estado = "OK";

    int comparar(String a, String b) {
        comparaciones++;
        return a.compareToIgnoreCase(b);
    }
}
