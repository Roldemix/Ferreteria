
package com.ferremas.ferremas.Repository;


import com.ferremas.ferremas.entity.Bodega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BodegaRepository extends JpaRepository<Bodega, Integer>  {

    

}
