package com.pansiyon.pansiyon.service;

import com.pansiyon.pansiyon.model.Oda;
import com.pansiyon.pansiyon.repository.OdaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OdaService {

    @Autowired
    private OdaRepository odaRepository;

    public List<Oda> tumOdalariGetir() {
        return odaRepository.findAll();
    }

    @Transactional
    public void odaDurumGuncelle(String odaNo, String yeniDurum, String musteriAd) {
        if (odaNo == null || odaNo.isEmpty()) {
            return;
        }
        String temizOdaNo = odaNo.trim();
        List<Oda> tumOdalar = odaRepository.findAll();

        Oda hedefOda = tumOdalar.stream()
                .filter(o -> {
                    if (o.getOdaNo() == null) return false;
                    String dbOdaNo = String.valueOf(o.getOdaNo()).trim();
                    return dbOdaNo.equalsIgnoreCase(temizOdaNo.trim()) ;
                })
                .findFirst()
                .orElse(null);

        if (hedefOda != null) {
            hedefOda.setDurum(yeniDurum);
            hedefOda.setMusteriAd(musteriAd);
            odaRepository.save(hedefOda);
            System.out.println(" BAŞARILI: Oda " + hedefOda.getOdaNo() + " durumu " + yeniDurum + " yapıldı!");
        } else {
            System.out.println(" UYARI: Veritabanında '" + temizOdaNo + "' numaralı bir oda bulunamadı!");
        }
    }
}