package prog3.prog3.repository;

import org.springframework.data.neo4j.repository.ReactiveNeo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import prog3.prog3.model.Jugador;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

public interface JugadorRepository extends ReactiveNeo4jRepository<Jugador, String> {
    Mono<Jugador> findByNombre(String nombre);

    @Query("MATCH (jugador:Jugador {nombre: $nombreJugador}), (equipo:Equipo {nombre: $nombreEquipo}) " +
            "MERGE (jugador)-[:CONTRATADO_POR]->(equipo) " +
            "RETURN jugador")
    Mono<Jugador> contratarJugador(@Param("nombreJugador") String nombreJugador, @Param("nombreEquipo") String nombreEquipo);

    List<Jugador> findByValorMercadoLessThanEqual(Double presupuesto);
}