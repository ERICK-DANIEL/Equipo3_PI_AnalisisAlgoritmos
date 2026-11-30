import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if(args.length==1 && args[0].equals("--experimento")) { Experimento.ejecutar(new int[]{1000,10000,50000}); return; }
        ArrayList<String> estudiantes=new ArrayList<>();
        try(Scanner sc=new Scanner(System.in)) {
            while(true) {
                System.out.println("\n===== Menú de estudiantes =====");
                System.out.println("1. Ingresar estudiante\n2. Listar estudiantes");
                for(int a=0;a<6;a++) System.out.println((a+3)+". Ordenar por "+Algoritmos.NOMBRES[a]);
                System.out.println("9. Búsqueda binaria\n10. Comparar algoritmos (tamaño personalizado)\n11. Experimento final (54 pruebas)\n0. Salir");
                System.out.print("Opción: ");
                if(!sc.hasNextLine()) return;
                int opcion;
                try { opcion=Integer.parseInt(sc.nextLine().trim()); } catch(NumberFormatException e) { System.out.println("Entrada inválida."); continue; }
                if(opcion==0) return;
                if(opcion==1) {
                    System.out.print("Nombre: "); String nombre=sc.nextLine().trim();
                    if(nombre.isEmpty()) System.out.println("El nombre no puede estar vacío.");
                    else { estudiantes.add(nombre); System.out.println("Estudiante agregado."); }
                } else if(opcion==2) {
                    if(estudiantes.isEmpty()) System.out.println("Lista vacía.");
                    else for(String nombre:estudiantes) System.out.println(nombre);
                } else if(opcion>=3 && opcion<=8) {
                    Metricas m=Algoritmos.ordenar(estudiantes,opcion-3);
                    System.out.printf("Comparaciones: %d%nIntercambios: %d%nEscrituras: %d%nTiempo: %.4f ms%nEstado: %s%n",m.comparaciones,m.intercambios,m.escrituras,m.tiempoMs,m.estado);
                } else if(opcion==9) {
                    if(estudiantes.isEmpty()) { System.out.println("Lista vacía."); continue; }
                    if(!Algoritmos.estaOrdenada(estudiantes)) { System.out.println("Ordena la lista primero."); continue; }
                    System.out.print("Nombre a buscar: "); String objetivo=sc.nextLine().trim();
                    long inicio=System.nanoTime(); int indice=Algoritmos.busquedaBinaria(estudiantes,objetivo);
                    double ms=(System.nanoTime()-inicio)/1_000_000.0;
                    System.out.println(indice<0?"Nombre no encontrado.":"Encontrado en índice: "+indice);
                    System.out.printf("Tiempo: %.4f ms%n",ms);
                } else if(opcion==10) {
                    System.out.print("Tamaño: ");
                    try { int n=Integer.parseInt(sc.nextLine().trim()); if(n<2) System.out.println("Mínimo 2."); else Experimento.ejecutar(new int[]{n}); }
                    catch(NumberFormatException e) { System.out.println("Entrada inválida."); }
                } else if(opcion==11) Experimento.ejecutar(new int[]{1000,10000,50000});
                else System.out.println("Opción no válida.");
            }
        }
    }
}
