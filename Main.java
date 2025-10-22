import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaDoble<String> lista = new ListaDoble<>();

        int opcion;
        do {
            System.out.println("\n--- MENU LISTA DOBLEMENTE LIGADA ---");
            System.out.println("1. Adicionar");
            System.out.println("2. Mostrar hacia adelante");
            System.out.println("3. Mostrar hacia atras");
            System.out.println("4. Ordenar descendentemente");
            System.out.println("5. Verificar si existe un elemento");
            System.out.println("6. Mostrar moda(s)");
            System.out.println("7. Mostrar grafico");
            System.out.println("8. Eliminar una ocurrencia");
            System.out.println("9. Eliminar todas las ocurrencias");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese un valor (texto): ");
                    String valor = sc.nextLine();
                    lista.adicionar(valor);
                    System.out.println("Elemento agregado correctamente.");
                    break;

                case 2:
                    System.out.println("Lista hacia adelante:");
                    lista.mostrarAdelante();
                    break;

                case 3:
                    System.out.println("Lista hacia atras:");
                    lista.mostrarAtras();
                    break;

                case 4:
                    lista.ordenarDesc();
                    System.out.println("Lista ordenada descendentemente:");
                    lista.mostrarAdelante();
                    break;

                case 5:
                    System.out.print("Ingrese el valor a buscar: ");
                    String buscar = sc.nextLine();
                    if (lista.existe(buscar))
                        System.out.println("El elemento SI existe en la lista.");
                    else
                        System.out.println("El elemento NO existe en la lista.");
                    break;

                case 6:
                    lista.mostrarModas();
                    break;

                case 7:
                    lista.mostrarGrafico();
                    break;

                case 8:
                    System.out.print("Ingrese el valor a eliminar: ");
                    String uno = sc.nextLine();
                    lista.eliminarUna(uno);
                    break;

                case 9:
                    System.out.print("Ingrese el valor a eliminar: ");
                    String todos = sc.nextLine();
                    lista.eliminarTodas(todos);
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion invalida, intente nuevamente.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
