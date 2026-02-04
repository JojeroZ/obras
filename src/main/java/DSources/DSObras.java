package DSources;

public class DSObras {
    private String codigo;
    private String descripcion;
    private String fechaTermina;
    private int descuento;

    public DSObras(String codigo, String descripcion, String fechaTermina, int descuento) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.fechaTermina = fechaTermina;
        this.descuento = descuento;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFechaTermina() { return fechaTermina; }
    public void setFechaTermina(String fechaTermina) { this.fechaTermina = fechaTermina; }

    public int getDescuento() { return descuento; }
    public void setDescuento(int descuento) { this.descuento = descuento; }

    @Override
    public String toString() {
        return descripcion; // Para que el ComboBox en FServicios muestre la descripción
    }
}