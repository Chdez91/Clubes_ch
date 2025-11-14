package com.example.clubesrelacionales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.clubesrelacionales.model.Jugador;

public interface JugadorRepository extends JpaRepository<Jugador, Long> {
}
