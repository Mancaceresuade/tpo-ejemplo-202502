package prog3.prog3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import prog3.prog3.model.Jugador;
import prog3.prog3.repository.JugadorRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/jugadores")
public class JugadorController {
    @Autowired
    private JugadorRepository jugadorRepository;

    @GetMapping(value = { "", "/" }, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    Flux<Jugador> getJugadores() {
        return jugadorRepository.findAll();
    }

    @PostMapping // Mapea las solicitudes POST a /jugadores
    @ResponseStatus(HttpStatus.CREATED) // Devuelve un estado 201 Created si se guarda correctamente
    public Mono<Jugador> createJugador(@RequestBody Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    @GetMapping("/presupuestar")
    public ResponseEntity<List<Jugador>> getJugadoresByPresupuesto(@RequestParam Double presupuesto) {
        List<Jugador> jugadores = jugadorRepository.findAll().collectList().block();

        jugadores.sort((a, b) -> Double.compare(b.getValorMercado(), a.getValorMercado()));
        List<Jugador> seleccionados = new ArrayList<>();
        double costo = 0;

        for (Jugador j : jugadores) {
            if (costo + j.getValorMercado() <= presupuesto) {
                seleccionados.add(j);
                costo += j.getValorMercado();
            }
        }
        return ResponseEntity.ok(seleccionados);
    }

}
