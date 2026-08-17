package Arian.demo.Service;

import Arian.demo.Entity.Bloque;
import Arian.demo.Repository.BloqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BloqueService {
    @Autowired
    private BloqueRepository bloqueRepository;

    public List<Bloque> listarTodos() {
        return bloqueRepository.findAll();
    }

    public Bloque guardar(Bloque bloque) {
        return bloqueRepository.save(bloque);
    }

    public Bloque obtenerPorId(String id) {
        return bloqueRepository.findById(id).orElse(null);
    }

    public void eliminar(String id) {
        bloqueRepository.deleteById(id);
    }
}
