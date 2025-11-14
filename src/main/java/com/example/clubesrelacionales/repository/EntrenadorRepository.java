package com.example.clubesrelacionales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.clubesrelacionales.model.Entrenador;

public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
}
