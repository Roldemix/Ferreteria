
package com.ferremas.ferremas.Controller;
import com.ferremas.ferremas.entity.Comuna;
import com.ferremas.ferremas.repository.ComunaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/comunas")
public class ComunaController {
    
     @Autowired
    private ComunaRepository comunaRepository;
    @GetMapping
    public List<Comuna> leerComuna() {
        return comunaRepository.findAll();
    }

     @PostMapping("/Comuna")
    public Comuna crearComuna (@RequestBody Comuna comuna) {
        return comunaRepository.save(comuna);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Comuna> getById(@PathVariable int id) {
        return comunaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Comuna create(@RequestBody Comuna obj) {
        return comunaRepository.save(obj);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comuna> update(@PathVariable int id, @RequestBody Comuna objDetails) {
        return comunaRepository.findById(id)
                .map(obj -> {
                  obj.setIdComuna(objDetails.getIdComuna());
                  obj.setNombreComuna(objDetails.getNombreComuna());
                    return ResponseEntity.ok(comunaRepository.save(obj));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return comunaRepository.findById(id)
                .map(obj -> {
                    comunaRepository.delete(obj);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
