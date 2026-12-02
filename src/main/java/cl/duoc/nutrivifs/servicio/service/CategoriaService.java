package cl.duoc.nutrivifs.servicio.service;

import cl.duoc.nutrivifs.exception.NoEncontradoException;
import cl.duoc.nutrivifs.exception.ReglaNegocioException;
import cl.duoc.nutrivifs.servicio.dto.CategoriaServicioDTO;
import cl.duoc.nutrivifs.servicio.model.Categoria;
import cl.duoc.nutrivifs.servicio.repository.CategoriaRepository;
import cl.duoc.nutrivifs.servicio.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaServicioRepository;

    @Autowired
    private ServicioRepository servicioRepository;

    public List<CategoriaServicioDTO> listar(){
        return categoriaServicioRepository.findAll().stream().map(this::aDTO).toList();
    }

    public CategoriaServicioDTO buscarPorId(Long id){
        return aDTO(buscar(id));
    }

    public CategoriaServicioDTO registrar(CategoriaServicioDTO dto){
        Categoria categoria = new Categoria();
        categoria.setNombre(dto.nombre().trim());
        return aDTO(categoriaServicioRepository.save(categoria));
    }

    public CategoriaServicioDTO actualizar(Long id, CategoriaServicioDTO dto){
        Categoria categoria = buscar(id);
        categoria.setNombre(dto.nombre().trim());
        return aDTO(categoriaServicioRepository.save(categoria));
    }

    public void eliminar(Long id){
        Categoria categoria = buscar(id);
        if (servicioRepository.existsByCategoria_IdCategoria(id)) {
            throw new ReglaNegocioException("No se puede eliminar: la categoría tiene servicios asociados.");
        }
        categoriaServicioRepository.delete(categoria);
    }

    private Categoria buscar(Long id){
        return categoriaServicioRepository.findById(id)
                .orElseThrow(() -> new NoEncontradoException("Categoría de servicio no encontrada: " + id));
    }

    private CategoriaServicioDTO aDTO(Categoria c){
        return new CategoriaServicioDTO(c.getIdCategoria(), c.getNombre());
    }

}