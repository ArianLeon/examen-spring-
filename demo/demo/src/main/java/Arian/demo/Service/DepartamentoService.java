package Arian.demo.Service;

import Arian.demo.Entity.Departamento;
import Arian.demo.Repository.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartamentoService {
    @Autowired
    private DepartamentoRepository departamentoRepository;

    public List<Departamento> listarTodos() {
        return departamentoRepository.findAll();
    }

    public Departamento guardar(Departamento departamento) {
        return departamentoRepository.save(departamento);
    }

    public Departamento obtenerPorId(String id) {
        return departamentoRepository.findById(id).orElse(null);
    }

    public void eliminar(String id) {
        departamentoRepository.deleteById(id);
    }
}
