package Arian.demo.Service;

import Arian.demo.Entity.Condomino;
import Arian.demo.Repository.CondominoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CondominoService {
    @Autowired
    private CondominoRepository condominoRepository;

    public List<Condomino> listarTodos() {
        return condominoRepository.findAll();
    }

    public Condomino guardar(Condomino condomino) {
        return condominoRepository.save(condomino);
    }

    public Condomino obtenerPorId(String id) {
        return condominoRepository.findById(id).orElse(null);
    }

    public void eliminar(String id) {
        condominoRepository.deleteById(id);
    }
}
