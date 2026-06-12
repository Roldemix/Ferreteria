
package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.Repository.CategoriaRepository;
import com.ferremas.ferremas.entity.Categoria;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    
     @Autowired
    private CategoriaRepository categoriaRepository;
    @GetMapping
    public List<Categoria> leerComuna() {
        return categoriaRepository.findAll();
    }

     @PostMapping("/Categorias")
    public Categoria crearCategoria (@RequestBody Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> getById(@PathVariable int id) {
        return categoriaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return categoriaRepository.findById(id)
                .map(obj -> {
                    categoriaRepository.delete(obj);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> update(@PathVariable int id, @RequestBody Categoria objDetails) {
        return categoriaRepository.findById(id)
                .map(obj -> {
                    obj.setIdCategoria(objDetails.getIdCategoria());
                    obj.setNombreCategoria(objDetails.getNombreCategoria());
                    return ResponseEntity.ok(categoriaRepository.save(obj));
                }).orElse(ResponseEntity.notFound().build());
    }
}