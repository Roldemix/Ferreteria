
package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.repository.DireccionRepository;
import com.ferremas.ferremas.entity.Direccion;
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
@RequestMapping("/api/direcciones")
public class DireccionController {
    
     @Autowired
    private DireccionRepository direccionRepository;
    @GetMapping
    public List<Direccion> leerDireccion() {
        return direccionRepository.findAll();
    }

     @PostMapping("/Direccion")
    public Direccion crearDireccion (@RequestBody Direccion direccion) {
        return direccionRepository.save(direccion);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Direccion> getById(@PathVariable int id) {
        return direccionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Direccion create(@RequestBody Direccion obj) {
        return direccionRepository.save(obj);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Direccion> update(@PathVariable int id, @RequestBody Direccion objDetails) {
        return direccionRepository.findById(id)
                .map(obj -> {
                    // TODO: set updated fields
                    return ResponseEntity.ok(direccionRepository.save(obj));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return direccionRepository.findById(id)
                .map(obj -> {
                    direccionRepository.delete(obj);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}