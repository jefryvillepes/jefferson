package services;

import com.pescadito.combinados.model.Combinado;
import com.pescadito.combinados.repository.CombinadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CombinadoService {

    private final CombinadoRepository repository;

    public CombinadoService(CombinadoRepository repository) {
        this.repository = repository;
    }

    public List<Combinado> listar() {
        return repository.findAll();
    }

    public Combinado buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Combinado crear(Combinado combinado) {
        return repository.save(combinado);
    }

    public Combinado actualizar(Long id, Combinado data) {
        Combinado c = buscarPorId(id);
        if (c == null) return null;

        c.setNombre(data.getNombre());
        c.setDescripcion(data.getDescripcion());
        c.setPrecio(data.getPrecio());
        c.setDisponible(data.getDisponible());
        c.setCategoria(data.getCategoria());

        return repository.save(c);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public List<Combinado> buscarDisponibles() {
        return repository.findByDisponible(true);
    }
}