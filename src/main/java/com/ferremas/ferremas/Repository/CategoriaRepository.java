package com.ferremas.ferremas.Repository;

import com.ferremas.ferremas.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    // ✅ Permite buscar categoría por nombre
    Categoria findByNombreCategoria(String nombreCategoria);
}
