package com.pansiyon.pansiyon.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "gelir-gider")
public class GelirGider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String musteriAdSoyad;
    private String odaNo;
    private String tcNo;
    private String telefon;
    private Double alinanUcret;
    private String islemTarihi;

    public GelirGider() {}

    public GelirGider(String musteriAdSoyad, String odaNo, Double alinanUcret, String islemTarihi) {
        this.musteriAdSoyad = musteriAdSoyad;
        this.odaNo = odaNo;
        this.alinanUcret = alinanUcret;
        this.islemTarihi = islemTarihi;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getMusteriAdSoyad() {
        return musteriAdSoyad;
    }
    public void setMusteriAdSoyad(String musteriAdSoyad) {
        this.musteriAdSoyad = musteriAdSoyad;
    }
    public String getOdaNo() {
        return odaNo;
    }
    public void setOdaNo(String odaNo) {
        this.odaNo = odaNo;
    }
    public String getTcNo() {
        return tcNo;
    }
    public void setTcNo(String tcNo) {
        this.tcNo = tcNo;
    }
    public String getTelefon() {
        return telefon;
    }
    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
    public Double getAlinanUcret() {
        return alinanUcret;
    }
    public void setAlinanUcret(Double alinanUcret) {
        this.alinanUcret = alinanUcret;
    }
    public String getIslemTarihi() {
        return islemTarihi;
    }
    public void setIslemTarihi(String islemTarihi) {
        this.islemTarihi = islemTarihi;
    }
}