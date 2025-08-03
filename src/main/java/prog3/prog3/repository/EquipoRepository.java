package prog3.prog3.repository;

import org.springframework.data.neo4j.repository.ReactiveNeo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import prog3.prog3.model.Equipo;
import prog3.prog3.model.Jugador;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import prog3.prog3.dto.JugadorConEquipoDTO;


public interface EquipoRepository extends ReactiveNeo4jRepository<Equipo, String> {
    Mono<Equipo> findByNombre(String nombre);

    @Query("MATCH (equipo:Equipo {nombre: $nombreEquipo})<-[:CONTRATADO_POR]-(jugador:Jugador) RETURN jugador")
    Flux<Jugador> findJugadoresByNombreEquipo(@Param("nombreEquipo") String nombreEquipo);

    @Query("MATCH (equipo:Equipo)<-[:CONTRATADO_POR]-(jugador:Jugador) RETURN equipo.nombre AS nombreEquipo, jugador")
    Flux<JugadorConEquipoDTO> findAllJugadoresConEquipo();

}