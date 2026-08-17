package Arian.demo.Controller;

import Arian.demo.Entity.Bloque;
import Arian.demo.Service.BloqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bloques")
@CrossOrigin(origins = "http://localhost:4200")
public class BloqueController {
    @Autowired
    private BloqueService bloqueService;

    @GetMapping
    public List<Bloque> listar() {
        return bloqueService.listarTodos();
    }

    @GetMapping("/{id}")
    public Bloque obtener(@PathVariable String id) {
        return bloqueService.obtenerPorId(id);
    }

    @PostMapping
    public Bloque guardar(@RequestBody Bloque bloque) {
        return bloqueService.guardar(bloque);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        bloqueService.eliminar(id);
    }
}
