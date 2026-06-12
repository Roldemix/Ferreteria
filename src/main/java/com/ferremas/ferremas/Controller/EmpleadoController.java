package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.entity.Empleado;
import com.ferremas.ferremas.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
    
     @Autowired
    private EmpleadoRepository empleadoRepository;
    @GetMapping
    public List<Empleado> leerEmpleados() {
        return empleadoRepository.findAll();
    }

     @PostMapping("/Empleados")
    public Empleado crearEmpleado(@RequestBody Empleado empleado) {
        return empleadoRepository.save(empleado);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> getById(@PathVariable int id) {
        return empleadoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Empleado create(@RequestBody Empleado obj) {
        return empleadoRepository.save(obj);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> update(@PathVariable int id, @RequestBody Empleado objDetails) {
        return empleadoRepository.findById(id)
                .map(obj -> {
                    obj.setIdEmpleado(obj.getIdEmpleado());
                    obj.setNombreEmpleado(obj.getApellidoEmpleado());
                    obj.setApellidoEmpleado(obj.getApellidoEmpleado());
                    obj.setCargo(obj.getCargo());
                    obj.setCorreoEmpleado(obj.getCorreoEmpleado());
                    obj.setRutEmpleado(obj.getRutEmpleado());
                    return ResponseEntity.ok(empleadoRepository.save(obj));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return empleadoRepository.findById(id)
                .map(obj -> {
                    empleadoRepository.delete(obj);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }

    
}