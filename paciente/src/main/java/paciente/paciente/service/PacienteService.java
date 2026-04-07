package paciente.paciente.service;

import paciente.paciente.model.Paciente;
import paciente.paciente.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repositorio) {
        this.repository = repositorio;
    }

    public void registrar(Paciente paciente) {
        repository.save(paciente);
    }

    public List<Paciente> consultar() {
        return repository.getAll();
    }

    public void eliminar(Integer id) {
        repository.eliminar(id);
    }

    public void actualizar(Paciente paciente) {
        Paciente existente = repository.buscarPorId(paciente.getIdentificacion());
        if (existente == null) {
            System.out.println("Paciente no encontrado");
            return;
        }
        repository.actualizar(paciente);
    }

    public void marcarAtendido(Integer id, boolean atendido) {
        Paciente existente = repository.buscarPorId(id);
        if (existente != null) {
            existente.setAtendido(atendido);
            repository.actualizar(existente);
        } else {
            System.out.println("Paciente no encontrado");
        }
    }
}