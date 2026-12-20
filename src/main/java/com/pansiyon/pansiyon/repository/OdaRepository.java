package com.pansiyon.pansiyon.repository;

import com.pansiyon.pansiyon.model.Oda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OdaRepository extends JpaRepository<Oda, Long> {
    @Modifying
    @Query("UPDATE Oda o SET o.durum = :durum, o.musteriAd = :musteriAd WHERE o.odaNo = :odaNo")
    void updateOdaDurumuVeMusteri(@Param("odaNo") String odaNo, @Param("durum") String durum, @Param("musteriAd") String musteriAd);
}