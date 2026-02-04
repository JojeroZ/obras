package DSources;

public class DSTrabajadores {
    // Atributos originales de tu archivo
    private String Nif;
    private String Descripcion; // "Nombre + trozo NIF" (Viene de la SQL)
    private String Nombre;      // Nombre limpio (Para editar)
    private String Poblacion;
    private int PVP_Hora;
    private int Tipo;
    
    public DSTrabajadores() {}

    public DSTrabajadores(String Nif, String Descripcion, String Nombre, String Poblacion, int PVP_Hora, int Tipo) {
        this.Nif = Nif;
        this.Descripcion = Descripcion;
        this.Nombre = Nombre;
        this.Poblacion = Poblacion;
        this.PVP_Hora = PVP_Hora;
        this.Tipo = Tipo;
    }
    
    // Getters y Setters
    public String getNif() { return Nif; }
    public void setNif(String Nif) { this.Nif = Nif; }

    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String Descripcion) { this.Descripcion = Descripcion; }
    
    public String getNombre() { return Nombre; }
    public void setNombre(String Nombre) { this.Nombre = Nombre; }
    
    public String getPoblacion() { return Poblacion; }
    public void setPoblacion(String Poblacion) { this.Poblacion = Poblacion; }
    
    public int getPVP_Hora() { return PVP_Hora; }
    public void setPVP_Hora(int PVP_Hora) { this.PVP_Hora = PVP_Hora; }

    public int getTipo() { return Tipo; }
    public void setTipo(int Tipo) { this.Tipo = Tipo; }
    
    @Override
    public String toString() {
        return Descripcion; 
    }    
}