import java.util.ArrayList;
import java.util.Random;
import java.util.Locale;
import java.io.PrintWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Experimento {
    static void ejecutar(int[] tamanos) {
        Random rnd=new Random(42);
        ArrayList<String> calentamiento=GeneradorDatos.aleatorio(300,new Random(1));
        for(int i=0;i<5;i++) for(int a=0;a<6;a++) Algoritmos.ordenar(new ArrayList<>(calentamiento),a);
        try {
            Files.createDirectories(Path.of("docs"));
            try(PrintWriter csv=new PrintWriter(Files.newBufferedWriter(Path.of("docs/resultados.csv")))) {
                csv.println("n,caso,algoritmo,comparaciones,intercambios,escrituras,tiempo_ms,estado");
                System.out.printf("%7s %-10s %-16s %15s %15s %15s %14s %-20s%n","n","Caso","Algoritmo","Comparaciones","Intercambios","Escrituras","Tiempo (ms)","Estado");
                for(int n:tamanos) {
                    ArrayList<String> base=GeneradorDatos.aleatorio(n,rnd);
                    ArrayList<String> ordenado=GeneradorDatos.ordenado(base);
                    ArrayList<ArrayList<String>> casos=new ArrayList<>();
                    casos.add(base); casos.add(ordenado); casos.add(GeneradorDatos.inverso(ordenado));
                    String[] nombres={"Aleatorio","Ordenado","Inverso"};
                    for(int c=0;c<3;c++) for(int a=0;a<6;a++) {
                        Metricas m=Algoritmos.ordenar(new ArrayList<>(casos.get(c)),a);
                        System.out.printf(Locale.ROOT,"%7d %-10s %-16s %15d %15d %15d %14.4f %-20s%n",n,nombres[c],Algoritmos.NOMBRES[a],m.comparaciones,m.intercambios,m.escrituras,m.tiempoMs,m.estado);
                        csv.printf(Locale.ROOT,"%d,%s,%s,%d,%d,%d,%.6f,%s%n",n,nombres[c],Algoritmos.NOMBRES[a],m.comparaciones,m.intercambios,m.escrituras,m.tiempoMs,m.estado);
                        csv.flush();
                    }
                }
            }
            System.out.println("Resultados guardados en docs/resultados.csv (se reemplaza en cada experimento).");
        } catch(IOException e) { System.out.println("Error al guardar resultados: "+e.getMessage()); }
    }
}
