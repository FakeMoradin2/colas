import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ListaCola lista = new ListaCola();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\nMENU DE PEDIDOS");
            System.out.println("1. Ver productos");
            System.out.println("2. Añadir producto al pedido");
            System.out.println("3. Quitar producto en pedido");
            System.out.println("4. Ver listado del pedido");
            System.out.println("5. Dar salida a pedido");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    lista.verProductos();
                    break;
                case 2:
                    lista.InsertarNodo();
                    break;
                case 3:
                    lista.quitarProductoEnPedidos();
                    break;
                case 4:
                    lista.verListado();
                    break;
                case 5:
                    lista.desencolar();
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }
        }

        sc.close();
    }
}
