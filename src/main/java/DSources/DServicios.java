package DSources;

public class DServicios {
    private String nifTrab;
    private String codObra;
    private String fecha;
    private String horaEnt;
    private String horaSal;

    public DServicios(String nifTrab, String codObra, String fecha, String horaEnt, String horaSal) {
        this.nifTrab = nifTrab;
        this.codObra = codObra;
        this.fecha = fecha;
        this.horaEnt = horaEnt;
        this.horaSal = horaSal;
    }

    public String getNifTrab() { return nifTrab; }
    public void setNifTrab(String nifTrab) { this.nifTrab = nifTrab; }

    public String getCodObra() { return codObra; }
    public void setCodObra(String codObra) { this.codObra = codObra; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHoraEnt() { return horaEnt; }
    public void setHoraEnt(String horaEnt) { this.horaEnt = horaEnt; }

    public String getHoraSal() { return horaSal; }
    public void setHoraSal(String horaSal) { this.horaSal = horaSal; }
}