import java.util.Scanner;

public class ListaCola {
    private NodoCola primero;
    private NodoCola ultimo;
    private Scanner sc = new Scanner(System.in);

    public ListaCola() {
        primero = null;
        ultimo = null;
    }

    public void InsertarNodo() {
        System.out.println("¿Deseas agregar tacos a un pedido existente? (s/n): ");
        String resp = sc.next().trim().toLowerCase();

        if (resp.equals("s") || resp.equals("si")) {
            if (primero == null) {
                System.out.println("No hay pedidos en la cola. Se debe crear un pedido nuevo.");
                return;
            }

            System.out.println("Ingrese el ID del pedido al que desea añadir tacos: ");
            int idBuscado = sc.nextInt();

            NodoCola actual = primero;
            while (actual != null && actual.pedido.getIdPedido() != idBuscado) {
                actual = actual.siguiente;
            }

            if (actual == null) {
                System.out.println("No se encontró un pedido con ID " + idBuscado + ". Operación cancelada.");
                return;
            }

            System.out.println("Pedido encontrado: " + actual.pedido.toString());
            agregarTacosAPedido(actual.pedido);
            System.out.println("Pedido actualizado: " + actual.pedido.toString());
            return;
        }

        // Crear nuevo pedido
        Pedidos p = new Pedidos(); // el ID se asigna automáticamente en el constructor
        System.out.println("Ingrese el nombre: ");
        p.setNombre(sc.next());
        System.out.println("Ingrese el apellido paterno: ");
        p.setApellidoP(sc.next());
        System.out.println("Ingrese el apellido materno: ");
        p.setApellidoM(sc.next());

        System.out.println("Ahora ingresa cuántos tacos de cada tipo (si no quiere de un tipo escribe 0).");
        p.addPastor(leeCantidadValida("Pastor"));
        p.addBistec(leeCantidadValida("Bistec"));
        p.addBarbacoa(leeCantidadValida("Barbacoa"));
        p.addVegetariano(leeCantidadValida("Vegetariano"));

        if (p.getCantidadTotal() == 0) {
            System.out.println("No se agregaron tacos. Pedido no creado.");
            return;
        }

        NodoCola nuevo = new NodoCola(p);
        encolar(nuevo);
        System.out.println("Pedido agregado correctamente. ID asignado: " + p.getIdPedido());
        System.out.println(p.toString());
    }

    private int leeCantidadValida(String tipo) {
        System.out.print(tipo + ": ");
        int cant = sc.nextInt();
        while (cant < 0) {
            System.out.println("Cantidad inválida. Ingrese 0 o un número mayor o igual a 0: ");
            cant = sc.nextInt();
        }
        return cant;
    }

    private void agregarTacosAPedido(Pedidos p) {
        boolean seguir = true;
        while (seguir) {
            System.out.println("Elige el tipo de taco a añadir:");
            System.out.println("1) Pastor");
            System.out.println("2) Bistec");
            System.out.println("3) Barbacoa");
            System.out.println("4) Vegetariano");
            System.out.println("5) Terminar");
            int opc = sc.nextInt();
            switch (opc) {
                case 1:
                    int c1 = pideCantidad("¿Cuántos tacos pastor añadir?");
                    p.addPastor(c1);
                    break;
                case 2:
                    int c2 = pideCantidad("¿Cuántos tacos bistec añadir?");
                    p.addBistec(c2);
                    break;
                case 3:
                    int c3 = pideCantidad("¿Cuántos tacos barbacoa añadir?");
                    p.addBarbacoa(c3);
                    break;
                case 4:
                    int c4 = pideCantidad("¿Cuántos tacos vegetariano añadir?");
                    p.addVegetariano(c4);
                    break;
                case 5:
                    seguir = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private int pideCantidad(String mensaje) {
        System.out.println(mensaje);
        int agregar = sc.nextInt();
        while (agregar <= 0) {
            System.out.println("Cantidad inválida. Ingrese una cantidad mayor a 0: ");
            agregar = sc.nextInt();
        }
        return agregar;
    }

    // lógica de encolar (FIFO)
    private void encolar(NodoCola nodo) {
        if (primero == null) {
            primero = nodo;
            ultimo = nodo;
        } else {
            ultimo.siguiente = nodo;
            ultimo = nodo;
        }
    }

    public Pedidos desencolar() {
        if (primero == null) {
            System.out.println("La cola está vacía. No hay Pedidos para dar salida.");
            return null;
        }
        Pedidos p = primero.pedido;
        primero = primero.siguiente;
        if (primero == null) ultimo = null;
        System.out.println("Pedido con ID " + p.getIdPedido() + " fue despachado.");
        System.out.println("Resumen: " + p.toString());
        return p;
    }

    public void verListado() {
        if (primero == null) {
            System.out.println("No hay Pedidos en la cola.");
            return;
        }
        System.out.println("Listado de Pedidos (orden de llegada):");
        NodoCola actual = primero;
        while (actual != null) {
            System.out.println(actual.pedido.toString());
            actual = actual.siguiente;
        }
    }

    public void verProductos() {
        System.out.println("Productos disponibles:");
        System.out.println("1) Tacos pastor - Precio por taco: $20");
        System.out.println("2) Tacos bistec - Precio por taco: $20");
        System.out.println("3) Tacos barbacoa - Precio por taco: $20");
        System.out.println("4) Tacos vegetariano - Precio por taco: $20");
        System.out.println("Nota: Sólo se venden tacos en este sistema.");
    }

    public void quitarProductoEnPedidos() {
        if (primero == null) {
            System.out.println("No hay pedidos en la cola.");
            return;
        }
        System.out.println("Ingrese el ID del pedido al que desea quitar tacos: ");
        int id = sc.nextInt();

        NodoCola actual = primero;
        NodoCola anterior = null;
        while (actual != null && actual.pedido.getIdPedido() != id) {
            anterior = actual;
            actual = actual.siguiente;
        }

        if (actual == null) {
            System.out.println("No se encontró un pedido con ID " + id);
            return;
        }

        System.out.println("Pedido encontrado: " + actual.pedido.toString());

        System.out.println("Elige el tipo de taco a quitar:");
        System.out.println("1) Pastor");
        System.out.println("2) Bistec");
        System.out.println("3) Barbacoa");
        System.out.println("4) Vegetariano");
        int tipo = sc.nextInt();

        int cantidadActual;
        switch (tipo) {
            case 1:
                cantidadActual = actual.pedido.getPastor();
                quitarCantidadDePedido(actual, anterior, "pastor", cantidadActual, tipo);
                break;
            case 2:
                cantidadActual = actual.pedido.getBistec();
                quitarCantidadDePedido(actual, anterior, "bistec", cantidadActual, tipo);
                break;
            case 3:
                cantidadActual = actual.pedido.getBarbacoa();
                quitarCantidadDePedido(actual, anterior, "barbacoa", cantidadActual, tipo);
                break;
            case 4:
                cantidadActual = actual.pedido.getVegetariano();
                quitarCantidadDePedido(actual, anterior, "vegetariano", cantidadActual, tipo);
                break;
            default:
                System.out.println("Tipo inválido. Operación cancelada.");
        }
    }

    private void quitarCantidadDePedido(NodoCola actual, NodoCola anterior, String nombreTipo, int cantidadActual, int tipo) {
        if (cantidadActual == 0) {
            System.out.println("No hay tacos " + nombreTipo + " en este pedido.");
            return;
        }

        int toRemove;
        while (true) {
            System.out.println("¿Cuántos tacos " + nombreTipo + " desea quitar? (Cantidad actual: " + cantidadActual + "): ");
            toRemove = sc.nextInt();
            if (toRemove <= 0) {
                System.out.println("Cantidad inválida. Debe ser mayor a 0.");
                continue;
            }
            if (toRemove > cantidadActual) {
                System.out.println("No puedes quitar más de los que hay. Intente de nuevo.");
                continue;
            }
            break;
        }

        boolean removed = false;
        switch (tipo) {
            case 1: removed = actual.pedido.removePastor(toRemove); break;
            case 2: removed = actual.pedido.removeBistec(toRemove); break;
            case 3: removed = actual.pedido.removeBarbacoa(toRemove); break;
            case 4: removed = actual.pedido.removeVegetariano(toRemove); break;
        }

        if (!removed) {
            System.out.println("Error al quitar tacos. Operación cancelada.");
            return;
        }

        if (actual.pedido.getCantidadTotal() > 0) {
            System.out.println("Se actualizó la cantidad. Nuevo pedido: " + actual.pedido.toString());
        } else {
            // si queda 0 en total, eliminamos el nodo de la cola
            if (anterior == null) {
                // eliminar cabeza
                primero = actual.siguiente;
                if (primero == null) ultimo = null;
            } else {
                anterior.siguiente = actual.siguiente;
                if (anterior.siguiente == null) ultimo = anterior;
            }
            System.out.println("La cantidad resultó en 0. Pedido eliminado de la cola.");
        }
    }

    // revisar si cola está vacía (útil)
    public boolean estaVacia() {
        return primero == null;
    }
}
