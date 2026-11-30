import java.util.ArrayList;
import java.util.Random;

public class GeneradorDatos {
    static ArrayList<String> aleatorio(int n, Random rnd) {
        ArrayList<String> datos=new ArrayList<>(n);
        for(int i=0;i<n;i++) {
            StringBuilder sb=new StringBuilder();
            for(int k=0;k<8;k++) sb.append((char)('a'+rnd.nextInt(26)));
            datos.add(sb.toString());
        }
        return datos;
    }
    static ArrayList<String> ordenado(ArrayList<String> base) {
        ArrayList<String> copia=new ArrayList<>(base);
        Algoritmos.ordenar(copia,3);
        return copia;
    }
    static ArrayList<String> inverso(ArrayList<String> ordenado) {
        ArrayList<String> copia=new ArrayList<>(ordenado.size());
        for(int i=ordenado.size()-1;i>=0;i--) copia.add(ordenado.get(i));
        return copia;
    }
}
