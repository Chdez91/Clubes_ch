package com.example.clubesrelacionales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.clubesrelacionales.model.Competicion;

public interface CompeticionRepository extends JpaRepository<Competicion, Long> {
}
