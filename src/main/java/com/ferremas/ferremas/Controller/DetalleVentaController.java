package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.dto.DetalleVentaDTO;
import com.ferremas.ferremas.entity.*;
import com.ferremas.ferremas.Repository.DetalleVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/detalleventa")
@CrossOrigin(origins = "*") // Para frontend
public class DetalleVentaController {

    @Autowired
    private DetalleVentaRepository detalleVentaRepository;

    // ✅ GET: Listar todos en formato DTO
    @GetMapping
    public List<DetalleVentaDTO> obtenerTodos() {
        List<DetalleVenta> detalles = detalleVentaRepository.findAll();

        return detalles.stream().map(detalle -> {
            DetalleVentaDTO dto = new DetalleVentaDTO();
            dto.setIdDetalle(detalle.getIdDetalle());
            dto.setCantidad(detalle.getCantidad());

            Venta venta = detalle.getIdventa();
            if (venta != null) {
                dto.setFechaVenta(venta.getFechaVenta() != null ? venta.getFechaVenta().toString() : null);
                dto.setTipoDocumento(venta.getTipoDocumento());

                Cliente cliente = venta.getIdCliente();
                if (cliente != null) {
                    dto.setNombreCompletoCliente(cliente.getNombreCliente() + " " + cliente.getApellidoCliente());
                    dto.setRutCliente(cliente.getRutCliente());
                    Direccion direccion = cliente.getDireccion();
                    if (direccion != null) {
                        dto.setDireccionCliente(direccion.getNombreCalle() + " " + direccion.getNumeracion());
                    }
                }

                Empleado empleado = venta.getIdEmpleado();
                if (empleado != null) {
                    dto.setNombreCompletoEmpleado(empleado.getNombreEmpleado() + " " + empleado.getApellidoEmpleado());
                    dto.setRutEmpleado(empleado.getRutEmpleado());
                    dto.setCargoEmpleado(empleado.getCargo());
                }
            }

            Producto producto = detalle.getIdproducto();
            if (producto != null) {
                dto.setNombreProducto(producto.getNombreProducto());
                Categoria categoria = producto.getCategoria();
                if (categoria != null) {
                    dto.setCategoria(categoria.getNombreCategoria());
                }
            }

            return dto;
        }).collect(Collectors.toList());
    }

    // ✅ GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<DetalleVenta> obtenerPorId(@PathVariable int id) {
        return detalleVentaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ POST: Crear nuevo detalle
    @PostMapping
    public DetalleVenta crear(@RequestBody DetalleVenta nuevo) {
        return detalleVentaRepository.save(nuevo);
    }

    // ✅ PUT: Actualizar por ID
    @PutMapping("/{id}")
    public ResponseEntity<DetalleVenta> actualizar(@PathVariable int id, @RequestBody DetalleVenta datos) {
        return detalleVentaRepository.findById(id)
                .map(detalle -> {
                    detalle.setCantidad(datos.getCantidad());
                    detalle.setIdventa(datos.getIdventa());
                    detalle.setIdproducto(datos.getIdproducto());
                    return ResponseEntity.ok(detalleVentaRepository.save(detalle));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ DELETE: Eliminar por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminar(@PathVariable int id) {
        return detalleVentaRepository.findById(id)
                .map(detalle -> {
                    detalleVentaRepository.delete(detalle);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
