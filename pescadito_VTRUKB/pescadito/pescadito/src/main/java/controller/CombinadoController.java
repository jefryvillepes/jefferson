package controller;
import com.pescadito.combinados.model.Combinado;
import com.pescadito.combinados.services.CombinadoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/combinados")
public class CombinadoController {

    private final CombinadoService service;

    public CombinadoController(CombinadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Combinado> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Combinado obtener(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Combinado crear(@RequestBody Combinado combinado) {
        return service.crear(combinado);
    }

    @PutMapping("/{id}")
    public Combinado actualizar(@PathVariable Long id, @RequestBody Combinado combinado) {
        return service.actualizar(id, combinado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/disponibles")
    public List<Combinado> disponibles() {
        return service.buscarDisponibles();
    }
}