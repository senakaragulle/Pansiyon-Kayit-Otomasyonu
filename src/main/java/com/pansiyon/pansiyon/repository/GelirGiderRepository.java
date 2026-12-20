package com.pansiyon.pansiyon.repository;

import com.pansiyon.pansiyon.model.GelirGider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GelirGiderRepository extends JpaRepository<GelirGider, Long> {
}