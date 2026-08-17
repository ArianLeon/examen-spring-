package Arian.demo.Controller;

import Arian.demo.Entity.Departamento;
import Arian.demo.Service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
@CrossOrigin(origins = "http://localhost:4200")
public class DepartamentoController {
    @Autowired
    private DepartamentoService departamentoService;

    @GetMapping
    public List<Departamento> listar() {
        return departamentoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Departamento obtener(@PathVariable String id) {
        return departamentoService.obtenerPorId(id);
    }

    @PostMapping
    public Departamento guardar(@RequestBody Departamento departamento) {
        return departamentoService.guardar(departamento);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        departamentoService.eliminar(id);
    }
}
