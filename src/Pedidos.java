public class Pedidos {
    private static int contadorIds = 0; // contador autoincremental compartido
    private int idPedido;
    private String nombre;
    private String apellidoP;
    private String apellidoM;

    // Cantidades por tipo de taco
    private int pastor;
    private int bistec;
    private int barbacoa;
    private int vegetariano;

    private static final int PRECIO_POR_TACO = 20; // precio por taco (puedes cambiarlo)

    public Pedidos() {
        this.idPedido = ++contadorIds; // autoincremental al crear el objeto
        this.pastor = 0;
        this.bistec = 0;
        this.barbacoa = 0;
        this.vegetariano = 0;
    }

    // getters y setters simples
    public int getIdPedido() { return idPedido; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidoP() { return apellidoP; }
    public void setApellidoP(String apellidoP) { this.apellidoP = apellidoP; }

    public String getApellidoM() { return apellidoM; }
    public void setApellidoM(String apellidoM) { this.apellidoM = apellidoM; }

    // Métodos para manipular tacos por tipo
    public void addPastor(int c) { if (c>0) pastor += c; }
    public void addBistec(int c) { if (c>0) bistec += c; }
    public void addBarbacoa(int c) { if (c>0) barbacoa += c; }
    public void addVegetariano(int c) { if (c>0) vegetariano += c; }

    public boolean removePastor(int c) {
        if (c > 0 && c <= pastor) { pastor -= c; return true; }
        return false;
    }
    public boolean removeBistec(int c) {
        if (c > 0 && c <= bistec) { bistec -= c; return true; }
        return false;
    }
    public boolean removeBarbacoa(int c) {
        if (c > 0 && c <= barbacoa) { barbacoa -= c; return true; }
        return false;
    }
    public boolean removeVegetariano(int c) {
        if (c > 0 && c <= vegetariano) { vegetariano -= c; return true; }
        return false;
    }

    public int getCantidadTotal() {
        return pastor + bistec + barbacoa + vegetariano;
    }

    public int getPrecioTotal() {
        return getCantidadTotal() * PRECIO_POR_TACO;
    }

    public int getPastor() { return pastor; }
    public int getBistec() { return bistec; }
    public int getBarbacoa() { return barbacoa; }
    public int getVegetariano() { return vegetariano; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(idPedido)
                .append(" | Cliente: ").append(nombre == null ? "" : nombre)
                .append(" ").append(apellidoP == null ? "" : apellidoP)
                .append(" ").append(apellidoM == null ? "" : apellidoM)
                .append(" | Total tacos: ").append(getCantidadTotal())
                .append(" | Total a pagar: $").append(getPrecioTotal())
                .append("\n  Orden: ");

        boolean any = false;
        if (pastor > 0) { sb.append(pastor).append(" pastor"); any = true; }
        if (bistec > 0) {
            if (any) sb.append(" - ");
            sb.append(bistec).append(" bistec");
            any = true;
        }
        if (barbacoa > 0) {
            if (any) sb.append(" - ");
            sb.append(barbacoa).append(" barbacoa");
            any = true;
        }
        if (vegetariano > 0) {
            if (any) sb.append(" - ");
            sb.append(vegetariano).append(" vegetariano");
            any = true;
        }
        if (!any) sb.append("Sin tacos.");
        return sb.toString();
    }
}
