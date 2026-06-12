
package com.ferremas.ferremas.Repository;


import com.ferremas.ferremas.entity.EstadoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoProductoRepository extends JpaRepository<EstadoProducto, Integer> {

}
