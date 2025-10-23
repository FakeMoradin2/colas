public class NodoCola {
    public Pedidos pedido;
    public NodoCola siguiente;

    public NodoCola(Pedidos pedido) {
        this.pedido = pedido;
        this.siguiente = null;
    }
}
