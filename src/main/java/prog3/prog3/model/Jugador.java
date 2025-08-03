package prog3.prog3.model;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Node("Jugador")
public class Jugador {
    @Id
    private String id;
    private String nombre;
    private String posicion;
    private double valorMercado;

    // Constructor por defecto necesario para la deserialización
    public Jugador() {
    }

    public Jugador(String id, String nombre, String posicion, double valorMercado) {
        this.id = id;
        this.nombre = nombre;
        this.posicion = posicion;
        this.valorMercado = valorMercado;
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
    public String getPosicion() {
        return posicion;
    }
    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }
    public double getValorMercado() {
        return valorMercado;
    }
    public void setValorMercado(double valorMercado) {
        this.valorMercado = valorMercado;
    }
    @Override
    public String toString() {
        return "Jugador{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", posicion='" + posicion + '\'' +
                ", valorMercado=" + valorMercado +
                '}';
    }

}