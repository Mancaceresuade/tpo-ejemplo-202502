package prog3.prog3.model;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.HashSet;
import java.util.Set;

import static org.springframework.data.neo4j.core.schema.Relationship.Direction.INCOMING;

@Node("Equipo")
public class Equipo {
    @Id
    private String id;
    private String nombre;
    @Relationship(type = "CONTRATADO_POR", direction = INCOMING)
    private Set<Jugador> jugadores = new HashSet<>();

    public void agregarJugador(Jugador jugador) {
        System.out.println("Agregando jugador: " + jugador);
        jugadores.add(jugador);
    }

    // Constructor por defecto necesario para la deserialización
    public Equipo() {
    }

    public Equipo(String id, String nombre, Set<Jugador> jugadores) {
        this.id = id;
        this.nombre = nombre;
        this.jugadores = jugadores;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // getters y setters para jugadores
    public Set<Jugador> getJugadores() {
        return jugadores;
    }
    public void setJugadores(Set<Jugador> jugadores) {
        this.jugadores = jugadores;
    }
    @Override
    public String toString() {
        return "Equipo{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", jugadores=" + jugadores +
                '}';
    }





}
