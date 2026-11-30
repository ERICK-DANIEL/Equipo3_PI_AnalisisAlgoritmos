import java.util.ArrayList;

public class Algoritmos {
    static final String[] NOMBRES = {"Bubble Sort", "Selection Sort", "Insertion Sort", "Merge Sort", "Quick Sort", "Heap Sort"};

    static Metricas ordenar(ArrayList<String> lista, int algoritmo) {
        Metricas m = new Metricas();
        long inicio = System.nanoTime();
        try {
            switch (algoritmo) {
                case 0: bubble(lista, m); break;
                case 1: selection(lista, m); break;
                case 2: insertion(lista, m); break;
                case 3: mergeSort(lista, new String[lista.size()], 0, lista.size()-1, m); break;
                case 4: quickSort(lista, 0, lista.size()-1, m); break;
                case 5: heapSort(lista, m); break;
                default: throw new IllegalArgumentException("Algoritmo desconocido");
            }
        } catch (StackOverflowError e) {
            if (algoritmo != 4) throw e;
            m.estado = "StackOverflowError";
        }
        m.tiempoMs = (System.nanoTime()-inicio)/1_000_000.0;
        if (m.estado.equals("OK") && !estaOrdenada(lista)) m.estado = "ERROR";
        return m;
    }

    static void intercambio(ArrayList<String> a, int i, int j, Metricas m) {
        if (i == j) return;
        String temp = a.get(i);
        a.set(i, a.get(j));
        a.set(j, temp);
        m.intercambios++;
        m.escrituras += 2;
    }

    static void bubble(ArrayList<String> a, Metricas m) {
        for (int i=0; i<a.size()-1; i++) {
            boolean cambio = false;
            for (int j=0; j<a.size()-1-i; j++) {
                if (m.comparar(a.get(j), a.get(j+1)) > 0) {
                    intercambio(a,j,j+1,m); cambio = true;
                }
            }
            if (!cambio) break;
        }
    }

    static void selection(ArrayList<String> a, Metricas m) {
        for (int i=0; i<a.size()-1; i++) {
            int minimo=i;
            for (int j=i+1; j<a.size(); j++)
                if (m.comparar(a.get(j),a.get(minimo)) < 0) minimo=j;
            intercambio(a,i,minimo,m);
        }
    }

    static void insertion(ArrayList<String> a, Metricas m) {
        for (int i=1; i<a.size(); i++) {
            String clave=a.get(i);
            int j=i-1;
            while (j>=0 && m.comparar(a.get(j),clave)>0) {
                a.set(j+1,a.get(j)); m.escrituras++; j--;
            }
            a.set(j+1,clave); m.escrituras++;
        }
    }

    static void mergeSort(ArrayList<String> a, String[] aux, int izq, int der, Metricas m) {
        if (izq>=der) return;
        int medio=izq+(der-izq)/2;
        mergeSort(a,aux,izq,medio,m);
        mergeSort(a,aux,medio+1,der,m);
        for (int k=izq;k<=der;k++) { aux[k]=a.get(k); m.escrituras++; }
        int i=izq,j=medio+1;
        for (int k=izq;k<=der;k++) {
            if (i>medio) a.set(k,aux[j++]);
            else if (j>der) a.set(k,aux[i++]);
            else if (m.comparar(aux[i],aux[j])<=0) a.set(k,aux[i++]);
            else a.set(k,aux[j++]);
            m.escrituras++;
        }
    }

    static void quickSort(ArrayList<String> a, int izq, int der, Metricas m) {
        if (izq>=der) return;
        int p=lomuto(a,izq,der,m);
        quickSort(a,izq,p-1,m);
        quickSort(a,p+1,der,m);
    }

    static int lomuto(ArrayList<String> a,int izq,int der,Metricas m) {
        String pivote=a.get(der);
        int i=izq-1;
        for (int j=izq;j<der;j++) {
            if (m.comparar(a.get(j),pivote)<=0) intercambio(a,++i,j,m);
        }
        intercambio(a,i+1,der,m);
        return i+1;
    }

    static void heapSort(ArrayList<String> a, Metricas m) {
        for (int i=a.size()/2-1;i>=0;i--) heapify(a,a.size(),i,m);
        for (int i=a.size()-1;i>0;i--) {
            intercambio(a,0,i,m); heapify(a,i,0,m);
        }
    }

    static void heapify(ArrayList<String> a,int n,int i,Metricas m) {
        while (true) {
            int mayor=i, izq=2*i+1, der=2*i+2;
            if (izq<n && m.comparar(a.get(izq),a.get(mayor))>0) mayor=izq;
            if (der<n && m.comparar(a.get(der),a.get(mayor))>0) mayor=der;
            if (mayor==i) return;
            intercambio(a,i,mayor,m); i=mayor;
        }
    }

    static boolean estaOrdenada(ArrayList<String> a) {
        for(int i=1;i<a.size();i++) if(a.get(i-1).compareToIgnoreCase(a.get(i))>0) return false;
        return true;
    }

    static int busquedaBinaria(ArrayList<String> a,String objetivo) {
        int izq=0,der=a.size()-1;
        while(izq<=der) {
            int medio=izq+(der-izq)/2;
            int c=a.get(medio).compareToIgnoreCase(objetivo);
            if(c==0) return medio;
            if(c<0) izq=medio+1; else der=medio-1;
        }
        return -1;
    }
}
