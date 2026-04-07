package paciente.paciente.controller;

import paciente.paciente.model.Paciente;
import paciente.paciente.service.PacienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService servicio) {
        this.service = servicio;
    }

    @PostMapping
    public void registrar(@RequestBody Paciente paciente) {
        service.registrar(paciente);
    }

    @GetMapping
    public List<Paciente> consultar() {
        return service.consultar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

    @PutMapping
    public void actualizar(@RequestBody Paciente paciente) {
        service.actualizar(paciente);
    }

    @PatchMapping("/{id}/atendido")
    public void marcarAtendido(@PathVariable Integer id, @RequestParam boolean atendido) {
        service.marcarAtendido(id, atendido);
    }
}