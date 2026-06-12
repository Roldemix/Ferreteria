package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.dto.ClienteDTO;
import com.ferremas.ferremas.dto.ClienteDiCoDTO;
import com.ferremas.ferremas.entity.Cliente;
import com.ferremas.ferremas.entity.Comuna;
import com.ferremas.ferremas.entity.Direccion;
import com.ferremas.ferremas.repository.ClienteRepository;
import com.ferremas.ferremas.repository.ComunaRepository;
import com.ferremas.ferremas.repository.DireccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cliente")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private DireccionRepository direccionRepository;

    @Autowired
    private ComunaRepository comunaRepository;

    // GET: Obtener todos los clientes como DTO
    @GetMapping
    public List<ClienteDTO> getAllClientes() {
        return clienteRepository.findAll().stream().map(cliente -> {
            Direccion direccion = cliente.getDireccion();
            String comuna = direccion.getComuna().getNombreComuna();
            String calle = direccion.getNombreCalle();
            int numero = direccion.getNumeracion();
            String direccionCompleta = comuna + ", " + calle + " #" + numero;

            return new ClienteDTO(
                cliente.getIdCliente(),
                cliente.getNombreCliente(),
                cliente.getApellidoCliente(),
                cliente.getRutCliente(),
                cliente.getCorreoCliente(),
                direccionCompleta
            );
        }).collect(Collectors.toList());
    }

    // GET: Obtener cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getById(@PathVariable int id) {
        return clienteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Crear cliente directamente desde entidad Cliente
    @PostMapping
    public Cliente createCliente(@RequestBody Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    // POST: Crear cliente completo con dirección y comuna
    @PostMapping("/completo")
    public ResponseEntity<String> crearClienteCompleto(@RequestBody ClienteDiCoDTO dto) {

        Optional<Comuna> comunaOptional = comunaRepository.findByNombreComunaIgnoreCase(dto.getDireccion().getNombreComuna());

        Comuna comuna = comunaOptional.orElseGet(() -> {
            Comuna nuevaComuna = new Comuna();
            nuevaComuna.setNombreComuna(dto.getDireccion().getNombreComuna());
            return comunaRepository.save(nuevaComuna);
        });

        Direccion direccion = new Direccion();
        direccion.setNombreCalle(dto.getDireccion().getNombreCalle());
        direccion.setNumeracion(dto.getDireccion().getNumeracion());
        direccion.setComuna(comuna);
        direccion = direccionRepository.save(direccion);

        Cliente cliente = new Cliente();
        cliente.setRutCliente(dto.getRutCliente());
        cliente.setNombreCliente(dto.getNombreCliente());
        cliente.setApellidoCliente(dto.getApellidoCliente());
        cliente.setCorreoCliente(dto.getCorreoCliente());
        cliente.setDireccion(direccion);

        clienteRepository.save(cliente);

        return ResponseEntity.ok("Cliente creado correctamente con dirección y comuna.");
    }

    // PUT: Actualizar cliente por ID
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> update(@PathVariable int id, @RequestBody Cliente clienteActualizado) {
        return clienteRepository.findById(id)
                .map(cliente -> {
                    cliente.setNombreCliente(clienteActualizado.getNombreCliente());
                    cliente.setApellidoCliente(clienteActualizado.getApellidoCliente());
                    cliente.setRutCliente(clienteActualizado.getRutCliente());
                    cliente.setCorreoCliente(clienteActualizado.getCorreoCliente());
                    cliente.setDireccion(clienteActualizado.getDireccion());
                    return ResponseEntity.ok(clienteRepository.save(cliente));
                }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Eliminar cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return clienteRepository.findById(id)
                .map(cliente -> {
                    clienteRepository.delete(cliente);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
