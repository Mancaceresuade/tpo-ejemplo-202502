package prog3.prog3.dto;
import prog3.prog3.model.Jugador;
public class JugadorConEquipoDTO {
    private String nombreEquipo;
    private Jugador jugador;
    public JugadorConEquipoDTO(String nombreEquipo, Jugador jugador) {
        this.nombreEquipo = nombreEquipo;
        this.jugador = jugador;
    }
    public String getNombreEquipo() {
        return nombreEquipo;
    }
    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }
    public Jugador getJugador() {
        return jugador;
    }
    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    @Override
    public String toString() {
        return "JugadorConEquipoDTO{" +
                "nombreEquipo='" + nombreEquipo + '\'' +
                ", jugador=" + jugador +
                '}';
    }
}