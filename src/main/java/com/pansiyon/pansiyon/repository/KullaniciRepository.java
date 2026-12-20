package com.pansiyon.pansiyon.repository;

import com.pansiyon.pansiyon.model.Kullanici;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface KullaniciRepository extends JpaRepository<Kullanici, Long> {


    Optional<Kullanici> findByKullaniciAdi(String kullaniciAdi);
}