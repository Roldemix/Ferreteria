package com.ferremas.ferremas.repository;

import com.ferremas.ferremas.entity.Comuna;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComunaRepository extends JpaRepository<Comuna, Integer> {
    Optional<Comuna> findByNombreComunaIgnoreCase(String nombreComuna);
}
