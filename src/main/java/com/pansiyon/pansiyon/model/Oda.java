package com.pansiyon.pansiyon.model;

import jakarta.persistence.*;

@Entity
@Table(name = "odalar")
public class Oda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String odaNo;
    private String durum;
    private String musteriAd;
    private String tip;

    public Oda() {}

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getOdaNo() {
        return odaNo;
    }
    public void setOdaNo(String odaNo) {
        this.odaNo = odaNo;
    }
    public String getDurum() {
        return durum;
    }
    public void setDurum(String yeniDurum) {
        this.durum = yeniDurum;
    }
    public String getMusteriAd() {
        return musteriAd;
    }
    public void setMusteriAd(String musteriAd) {
        this.musteriAd = musteriAd;
    }
    public String getTip() {
        return tip;
    }
    public void setTip(String tip) {
        this.tip = tip;
    }
}