
package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.entity.Bodega;
import com.ferremas.ferremas.Repository.BodegaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/bodega")
public class BodegaController {

    @Autowired
    private BodegaRepository bodegaRepository;

    @GetMapping
    public List<Bodega> leerBodega() {
        return bodegaRepository.findAll();
    }

    @PostMapping
    public Bodega crearBodega(@RequestBody Bodega bodega) {
        return bodegaRepository.save(bodega);
    }
    
        @PutMapping("/{id}")
        public ResponseEntity<Bodega> update(@PathVariable int id, @RequestBody Bodega objDetails) {
            return bodegaRepository.findById(id)
                    .map(obj -> {
                        obj.setIdBodega(obj.getIdBodega());
                        obj.setIdCategoria(obj.getIdCategoria());
                        obj.setIdDireccion(obj.getIdDireccion());
                        obj.setIdEmpleado(obj.getIdEmpleado());
                        obj.setIdProducto(obj.getIdProducto());
                        return ResponseEntity.ok(bodegaRepository.save(obj));
                    }).orElse(ResponseEntity.notFound().build());
        }
        @GetMapping("/{id}")
        public ResponseEntity<Bodega> getById(@PathVariable int id) {
            return bodegaRepository.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }
      
        @DeleteMapping("/{id}")
        public ResponseEntity<Object> delete(@PathVariable int id) {
            return bodegaRepository.findById(id)
                    .map(obj -> {
                        bodegaRepository.delete(obj);
                        return ResponseEntity.noContent().build();
                    }).orElse(ResponseEntity.notFound().build());
        }
    
}