package com.pansiyon.pansiyon.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "musteriler")
@Getter
@Setter
public class Musteri {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ad;
    private String soyad;
    private String telefon;
    private String tcNo;
    private String odaNo;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate girisTarihi;

    private Integer gunSayisi;
    private Double gunlukUcret;
    private Double toplamUcret;

    private String ikinciAd;
    private String ikinciSoyad;
    private String ikinciTcNo;
    private String ikinciTelefon;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getAd() {
        return ad;
    }
    public void setAd(String ad) {
        this.ad = ad;
    }
    public String getSoyad() {
        return soyad;
    }
    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }
    public String getTelefon() {
        return telefon;
    }
    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }
    public String getTcNo() {
        return tcNo;
    }
    public void setTcNo(String tcNo) {
        this.tcNo = tcNo;
    }
    public String getOdaNo() {
        return odaNo;
    }
    public void setOdaNo(String odaNo) {
        this.odaNo = odaNo;
    }
    public LocalDate getGirisTarihi() {
        return girisTarihi;
    }
    public void setGirisTarihi(LocalDate girisTarihi) {
        this.girisTarihi = girisTarihi;
    }
    public Integer getGunSayisi() {
        return gunSayisi;
    }
    public void setGunSayisi(Integer gunSayisi) {
        this.gunSayisi = gunSayisi;
    }
    public Double getGunlukUcret() {
        return gunlukUcret;
    }
    public void setGunlukUcret(Double gunlukUcret) {
        this.gunlukUcret = gunlukUcret;
    }
    public Double getToplamUcret() {
        return toplamUcret;
    }
    public void setToplamUcret(Double toplamUcret) {
        this.toplamUcret = toplamUcret;
    }
    public String getIkinciAd() {
        return ikinciAd;
    }
    public void setIkinciAd(String ikinciAd) {
        this.ikinciAd = ikinciAd;
    }
    public String getIkinciSoyad() {
        return ikinciSoyad;
    }
    public void setIkinciSoyad(String ikinciSoyad) {
        this.ikinciSoyad = ikinciSoyad;
    }
    public String getIkinciTcNo() {
        return ikinciTcNo;
    }
    public void setIkinciTcNo(String ikinciTcNo) {
        this.ikinciTcNo = ikinciTcNo;
    }
    public String getIkinciTelefon() {
        return ikinciTelefon;
    }
    public void setIkinciTelefon(String ikinciTelefon) {
        this.ikinciTelefon = ikinciTelefon;
    }
}