package com.example.clubesrelacionales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.clubesrelacionales.model.Club;

public interface ClubRepository extends JpaRepository<Club, Long> {
}
