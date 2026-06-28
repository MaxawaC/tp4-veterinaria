package veterinaria;
public class Turno {
    private Mascota mascota;
    private String fecha;
    private String hora;
    private String motivo;
    private String estado;

    public Turno(
            Mascota mascota,
            String fecha,
            String hora,
            String motivo,
            String estado) {
        this.mascota = mascota;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.estado = estado;
    }

    public Mascota getMascota() {
        return mascota;
    }
    public String getFecha() {
        return fecha;
    }
    public String getHora() {
        return hora;
    }
    public String getMotivo() {
        return motivo;
    }
    public String getEstado() {
        return estado;
    }
}