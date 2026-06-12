
package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.Repository.EstadoProductoRepository;
import com.ferremas.ferremas.entity.EstadoProducto;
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
@RequestMapping("/api/estadoProducto")
public class EstadoProductoController {
    
     @Autowired
    private EstadoProductoRepository estadoProductoRepository;
    @GetMapping
    public List<EstadoProducto> leerEstadoProducto() {
        return estadoProductoRepository.findAll();
    }

     @PostMapping("/EstadoProducto")
    public EstadoProducto crearEstadoProducto (@RequestBody EstadoProducto estadoProducto) {
        return estadoProductoRepository.save(estadoProducto);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EstadoProducto> getById(@PathVariable int id) {
        return estadoProductoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public EstadoProducto create(@RequestBody EstadoProducto obj) {
        return estadoProductoRepository.save(obj);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoProducto> update(@PathVariable int id, @RequestBody EstadoProducto objDetails) {
        return estadoProductoRepository.findById(id)
                .map(obj -> {
                    // TODO: set updated fields
                    return ResponseEntity.ok(estadoProductoRepository.save(obj));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return estadoProductoRepository.findById(id)
                .map(obj -> {
                    estadoProductoRepository.delete(obj);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}