
package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.Repository.DespachoRepository;
import com.ferremas.ferremas.entity.Despacho;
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
@RequestMapping("/api/despacho")
public class DespachoController {
    
     @Autowired
    private DespachoRepository despachoRepository;
    @GetMapping
    public List<Despacho> leerDespacho() {
        return despachoRepository.findAll();
    }

     @PostMapping("/Despacho")
    public Despacho crearDespacho (@RequestBody Despacho despacho) {
        return despachoRepository.save(despacho);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Despacho> getById(@PathVariable int id) {
        return despachoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Despacho create(@RequestBody Despacho obj) {
        return despachoRepository.save(obj);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Despacho> update(@PathVariable int id, @RequestBody Despacho objDetails) {
        return despachoRepository.findById(id)
                .map(obj -> {
                    // TODO: set updated fields
                    return ResponseEntity.ok(despachoRepository.save(obj));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return despachoRepository.findById(id)
                .map(obj -> {
                    despachoRepository.delete(obj);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}