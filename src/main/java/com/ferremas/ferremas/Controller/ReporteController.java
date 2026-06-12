
package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.Repository.ReporteRepository;
import com.ferremas.ferremas.entity.Reporte;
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
@RequestMapping("/api/reporte")
public class ReporteController {
    
     @Autowired
    private ReporteRepository reporteRepository;
    @GetMapping
    public List<Reporte> leerReporte() {
        return reporteRepository.findAll();
    }

     @PostMapping("/Reporte")
    public Reporte crearReporte (@RequestBody Reporte reporte) {
        return reporteRepository.save(reporte);
    }
      @GetMapping("/{id}")
    public ResponseEntity<Reporte> getById(@PathVariable int id) {
        return reporteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Reporte> update(@PathVariable int id, @RequestBody Reporte objDetails) {
        return reporteRepository.findById(id)
                .map(obj -> {
                    // TODO: set updated fields
                    return ResponseEntity.ok(reporteRepository.save(obj));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return reporteRepository.findById(id)
                .map(obj -> {
                    reporteRepository.delete(obj);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}