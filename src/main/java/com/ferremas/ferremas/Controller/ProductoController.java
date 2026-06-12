package com.ferremas.ferremas.Controller;

import com.ferremas.ferremas.repository.ProductoRepository;
import com.ferremas.ferremas.Repository.CategoriaRepository;
import com.ferremas.ferremas.dto.ProductoDTO;
import com.ferremas.ferremas.entity.Categoria;
import com.ferremas.ferremas.entity.Producto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository; // 🔧 Necesario para buscar categoría por nombre
 
   @GetMapping
public List<ProductoDTO> obtenerProductos() {
    List<Producto> productos = productoRepository.findAll();

    return productos.stream().map(producto ->
        new ProductoDTO(
            producto.getIdProducto(),
            producto.getNombreProducto(),
            producto.getPrecio(),
            producto.getStock(),
            producto.getCategoria().getNombreCategoria(),
            producto.getImagen(),
                producto.getDescripcion()
        )
    ).toList();
}


    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable int id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Crear producto usando nombre_categoria en vez de id_categoria
    @PostMapping
    public ResponseEntity<?> crearProducto(@RequestBody Map<String, Object> body) {
        try {
            String nombreProducto = (String) body.get("nombre_producto");
            int precio = (int) body.get("precio");
            int stockMinimo = (int) body.get("stock_minimo");
            int stock = (int) body.get("stock");
            String imagen = (String) body.get("imagen");
            String descripcion = (String) body.get("descripcion");
            String nombreCategoria = (String) body.get("nombre_categoria");

            Categoria categoria = categoriaRepository.findByNombreCategoria(nombreCategoria);
            if (categoria == null) {
                return ResponseEntity.badRequest().body("Categoría no encontrada");
            }

            Producto producto = new Producto();
            producto.setNombreProducto(nombreProducto);
            producto.setPrecio(precio);
            producto.setStockMinimo(stockMinimo);
            producto.setStock(stock);
            producto.setImagen(imagen);
            producto.setDescripcion(descripcion);
            producto.setCategoria(categoria); // 💡 Relación establecida por objeto

            return ResponseEntity.ok(productoRepository.save(producto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // ✅ Actualizar producto usando nombre_categoria
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarProducto(@PathVariable int id, @RequestBody Map<String, Object> body) {
        return productoRepository.findById(id).map(producto -> {
            try {
                producto.setNombreProducto((String) body.get("nombre_producto"));
                producto.setPrecio((int) body.get("precio"));
                producto.setStockMinimo((int) body.get("stock_minimo"));
                producto.setStock((int) body.get("stock"));
                producto.setImagen((String) body.get("imagen"));
                producto.setDescripcion((String) body.get("descripcion"));

                String nombreCategoria = (String) body.get("nombre_categoria");
                Categoria categoria = categoriaRepository.findByNombreCategoria(nombreCategoria);
                if (categoria == null) {
                    return ResponseEntity.badRequest().body("Categoría no encontrada");
                }

                producto.setCategoria(categoria);

                return ResponseEntity.ok(productoRepository.save(producto));
            } catch (Exception e) {
                return ResponseEntity.badRequest().body("Error al actualizar: " + e.getMessage());
            }
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable int id) {
        return productoRepository.findById(id).map(producto -> {
            productoRepository.delete(producto);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
