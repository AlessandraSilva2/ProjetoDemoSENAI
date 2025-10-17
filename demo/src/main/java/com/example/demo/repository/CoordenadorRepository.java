package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Coordenador;

public interface CoordenadorRepository extends JpaRepository<Coordenador, Long> {
}
