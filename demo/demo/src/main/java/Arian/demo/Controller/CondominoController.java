package Arian.demo.Controller;

import Arian.demo.Entity.Condomino;
import Arian.demo.Service.CondominoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/condominos")
@CrossOrigin(origins = "http://localhost:4200")
public class CondominoController {
    @Autowired
    private CondominoService condominoService;

    @GetMapping
    public List<Condomino> listar() {
        return condominoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Condomino obtener(@PathVariable String id) {
        return condominoService.obtenerPorId(id);
    }

    @PostMapping
    public Condomino guardar(@RequestBody Condomino condomino) {
        return condominoService.guardar(condomino);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        condominoService.eliminar(id);
    }
}
