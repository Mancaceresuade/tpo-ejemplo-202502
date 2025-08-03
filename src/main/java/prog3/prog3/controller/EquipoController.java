package prog3.prog3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prog3.prog3.dto.JugadorConEquipoDTO;
import prog3.prog3.model.Equipo;
import prog3.prog3.model.Jugador;
import prog3.prog3.repository.EquipoRepository;
import prog3.prog3.repository.JugadorRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/equipos")
public class EquipoController {

    @Autowired
    private EquipoRepository equipoRepository;
    @Autowired
    private JugadorRepository jugadorRepository;

    @GetMapping(value = { "", "/" }, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    Flux<Equipo> getJugadores() {
        return equipoRepository.findAll();
    }


    @PostMapping // Mapea las solicitudes POST a /jugadores
    @ResponseStatus(HttpStatus.CREATED) // Devuelve un estado 201 Created si se guarda correctamente
    public Mono<Equipo> createEquipo(@RequestBody Equipo equipo) {
        return equipoRepository.save(equipo);
    }


    @PostMapping("/contratar")
    public Mono<ResponseEntity<Jugador>> contratarJugadorConCypher(@RequestParam String nombreJugador, @RequestParam String nombreEquipo) {
        return jugadorRepository.contratarJugador(nombreJugador, nombreEquipo)
                .map(jugadorActualizado -> {
                    if (jugadorActualizado == null) {
                        return ResponseEntity.notFound().build();
                    }
                    return ResponseEntity.ok(jugadorActualizado);
                });
    }

    @GetMapping("/jugadores")
    public Flux<Jugador> getJugadoresByEquipo(@RequestParam String nombreEquipo) {
        // Llama al método del repositorio que ejecuta la consulta Cypher.
        // Devuelve el Flux directamente.
        return equipoRepository.findJugadoresByNombreEquipo(nombreEquipo);
    }

    @GetMapping("/jugadores-con-equipo")
    public Flux<JugadorConEquipoDTO> getAllJugadoresConEquipo() {
        return equipoRepository.findAllJugadoresConEquipo();
    }
}


