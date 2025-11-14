package com.example.clubesrelacionales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.clubesrelacionales.model.Asociacion;

public interface AsociacionRepository extends JpaRepository<Asociacion, Long> {
}
