package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.Repository.VentaRepository;
import com.ferremas.ferremas.dto.VentaDTO;
import com.ferremas.ferremas.entity.Venta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/venta")
public class VentaController {

    @Autowired
    private VentaRepository ventaRepository;

    @GetMapping
public List<VentaDTO> getAllVentas() {
    return ventaRepository.findAll().stream().map(venta -> {
        // Cliente
        String nombreCompletoCliente = venta.getIdCliente().getNombreCliente() + " " + venta.getIdCliente().getApellidoCliente();
        String rutCliente = venta.getIdCliente().getRutCliente();
        String direccionCliente = venta.getIdCliente().getDireccion().getComuna().getNombreComuna() + ", "
                + venta.getIdCliente().getDireccion().getNombreCalle() + " #" + venta.getIdCliente().getDireccion().getNumeracion();

        // Empleado
        String nombreCompletoEmpleado = venta.getIdEmpleado().getNombreEmpleado() + " " + venta.getIdEmpleado().getApellidoEmpleado();
        String rutEmpleado = venta.getIdEmpleado().getRutEmpleado();
        String cargoEmpleado = venta.getIdEmpleado().getCargo();

        // Producto
        String nombreProducto = venta.getProducto().getNombreProducto();

        // Construcción del DTO
        return new VentaDTO(
                venta.getIdVenta(),
                venta.getTipoDocumento(),
                venta.getFechaVenta(),
                venta.getTotalVenta(),
                nombreCompletoCliente,
                rutCliente,
                direccionCliente,
                nombreCompletoEmpleado,
                rutEmpleado,
                cargoEmpleado,
                nombreProducto
        );
    }).collect(Collectors.toList());
}


    @PostMapping("/Venta")
    public Venta crearVenta(@RequestBody Venta venta) {
        return ventaRepository.save(venta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venta> getById(@PathVariable int id) {
        return ventaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Venta> update(@PathVariable int id, @RequestBody Venta objDetails) {
        return ventaRepository.findById(id)
                .map(obj -> {
                    obj.setIdVenta(objDetails.getIdVenta());
                    obj.setFechaVenta(objDetails.getFechaVenta());
                    obj.setIdCliente(objDetails.getIdCliente());
                    obj.setIdEmpleado(objDetails.getIdEmpleado());
                    obj.setTipoDocumento(objDetails.getTipoDocumento());
                    obj.setTotalVenta(objDetails.getTotalVenta());
                    obj.setProducto(objDetails.getProducto());
                    return ResponseEntity.ok(ventaRepository.save(obj));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return ventaRepository.findById(id)
                .map(obj -> {
                    ventaRepository.delete(obj);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
