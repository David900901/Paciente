package paciente.paciente.repository;

import paciente.paciente.model.Paciente;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PacienteRepository {

    private List<Paciente> listaPacientes = new ArrayList<>();

    public void save(Paciente paciente) {
        listaPacientes.add(paciente);
    }

    public List<Paciente> getAll() {
        return listaPacientes;
    }

    public void eliminar(Integer id) {
        listaPacientes.removeIf(p -> p.getIdentificacion().equals(id));
    }

    public Paciente buscarPorId(Integer id) {
        for (Paciente p : listaPacientes) {
            if (p.getIdentificacion().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public void actualizar(Paciente actualizado) {
        for (int i = 0; i < listaPacientes.size(); i++) {
            if (listaPacientes.get(i).getIdentificacion().equals(actualizado.getIdentificacion())) {
                listaPacientes.set(i, actualizado);
                return;
            }
        }
    }
}