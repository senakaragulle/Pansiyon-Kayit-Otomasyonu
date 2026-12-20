package com.pansiyon.pansiyon.controller;

import com.pansiyon.pansiyon.model.GelirGider;
import com.pansiyon.pansiyon.model.Musteri;
import com.pansiyon.pansiyon.model.Oda;
import com.pansiyon.pansiyon.service.GelirGiderService;
import com.pansiyon.pansiyon.service.MusteriService;
import com.pansiyon.pansiyon.service.OdaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import com.pansiyon.pansiyon.repository.MusteriRepository;


import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

import static java.util.Locale.filter;

@Controller
public class MusteriController {

    @Autowired
    private MusteriService musteriService;

    @Autowired
    private OdaService odaService;

    @Autowired
    private GelirGiderService gelirGiderService;

    @Autowired
    private MusteriRepository musteriRepository;

    @GetMapping("/login")
    public String loginSayfasi(){
        return "login";
    }

    @GetMapping("/anasayfa")
    public String anasayfaGoster(Model model) {
        try {
            List<Musteri> tumMusteriler = musteriService.tumMusterileriGetir();
            int doluTekOdaSayisi = 0;
            int doluCiftOdaSayisi = 0;

            for (Musteri m : tumMusteriler) {
                if (m.getOdaNo() != null && !m.getOdaNo().trim().isEmpty()) {
                    if (m.getIkinciTcNo() != null && !m.getIkinciTcNo().trim().isEmpty()) {
                        doluCiftOdaSayisi++;
                    } else {
                        doluTekOdaSayisi++;
                    }
                }
            }
            model.addAttribute("doluTekOda", doluTekOdaSayisi);
            model.addAttribute("doluCiftOda", doluCiftOdaSayisi);
        } catch (Exception e) {
            model.addAttribute("doluTekOda", 0);
            model.addAttribute("doluCiftOda", 0);
        }
        return "anasayfa";
    }

    @GetMapping("/musteri/kayit")
    public String kayitSayfasi(Model model) {
        List<Musteri> aktifMusteriler = musteriService.tumMusterileriGetir();
        List<Integer> doluOdaNolar = new java.util.ArrayList<>();

        for (Musteri m : aktifMusteriler) {
            if (m.getOdaNo() != null) {
                try {
                    doluOdaNolar.add(Integer.parseInt(m.getOdaNo().toString()));
                } catch (Exception e) {

                }
            }
        }

        model.addAttribute("musteri", new Musteri());
        model.addAttribute("doluOdaNolar", doluOdaNolar);

        return "musteri-kayit";
    }

    @PostMapping("/musteri/kayit")
    public String musteriKaydet(@Valid @ModelAttribute("musteri") Musteri musteri, BindingResult result, Model model) {
        if (result.hasErrors()) {
            List<Musteri> aktifMusteriler = musteriService.tumMusterileriGetir();
            List<Integer> doluOdaNolar = new java.util.ArrayList<>();
            for (Musteri m : aktifMusteriler) {
                if (m.getOdaNo() != null) {
                    try { doluOdaNolar.add(Integer.parseInt(m.getOdaNo().toString())); } catch (Exception e) {}
                }
            }
            model.addAttribute("doluOdaNolar", doluOdaNolar);
            return "musteri-kayit";
        }

        musteriService.musteriKaydet(musteri);
        return "redirect:/musteri/liste";
    }
    @GetMapping("/musteri/liste")
    public String musterilerileriListele(Model model) {
        try{
            model.addAttribute("musteriler",musteriService.tumMusterileriGetir());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "musteri-listesi";
    }


    @GetMapping("/musteri/oda-durumu")
    public String odaDurumuGoster(Model model) {
        List<Oda> tumOdalari = odaService.tumOdalariGetir();
        List<Musteri> aktifMusteriler = musteriService.tumMusterileriGetir();
        List<Integer> odaNumaralari = new java.util.ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            odaNumaralari.add(i);
        }

        List<Integer> doluOdaNolar = new java.util.ArrayList<>();
        for (Musteri m : aktifMusteriler) {
            if (m.getOdaNo() != null) {
                try {

                    String sadeceSayi = String.valueOf(m.getOdaNo()).replaceAll("[^0-9]", "").trim();
                    if (!sadeceSayi.isEmpty()) {
                        doluOdaNolar.add(Integer.parseInt(sadeceSayi));
                    }
                } catch (Exception e) {

                }
            }
        }

        for (Oda oda : tumOdalari) {
            if (oda.getOdaNo() != null) {
                try {
                    String odaSayisi = String.valueOf(oda.getOdaNo()).replaceAll("[^0-9]", "").trim();
                    if (!odaSayisi.isEmpty() && doluOdaNolar.contains(Integer.parseInt(odaSayisi))) {
                        oda.setDurum("DOLU");
                    } else {
                        oda.setDurum("BOS");
                    }
                } catch (Exception e) {
                    // Koruma
                }
            }
        }


        model.addAttribute("odalar", tumOdalari);
        model.addAttribute("tumOdalari", tumOdalari);
        model.addAttribute("odaNolar", odaNumaralari);
        model.addAttribute("doluOdaNolar", doluOdaNolar);

        return "oda-durumu";
    }



    @GetMapping("/musteri/gelir-gider")
    public String gelirGiderRaporu(Model model) {
        try {
            List<GelirGider> raporListesi = gelirGiderService.tumGelirleriGetir();
            double toplamGelir = 0.0;

            if (raporListesi != null) {
                for (GelirGider g : raporListesi) {
                    if (g != null && g.getAlinanUcret() != null) {
                        toplamGelir += g.getAlinanUcret();
                    }
                }
            }
            model.addAttribute("arsivMusterileri", raporListesi != null ? raporListesi : new java.util.ArrayList<GelirGider>());
            model.addAttribute("toplamGelir", toplamGelir);
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("arsivMusterileri", new java.util.ArrayList<GelirGider>());
            model.addAttribute("toplamGelir", 0.0);
        }
        return "gelir-gider";
    }

    @GetMapping("/musteri/sil/{id}")
    public String musteriSil(@PathVariable("id") Long id) {
        try {
            Musteri m = musteriService.tumMusterileriGetir().stream()
                    .filter(musteri -> musteri.getId().equals(id))
                    .findFirst().orElse(null);

            if (m != null) {
                try {
                    GelirGider yeniGelir = new GelirGider();
                    yeniGelir.setAlinanUcret(m.getToplamUcret() != null ? m.getToplamUcret() : 0.0);
                   if(m.getIkinciAd() != null && !m.getIkinciAd().trim().isEmpty()) {
                       yeniGelir.setMusteriAdSoyad(m.getAd() + "" + m.getSoyad() + "&" + m.getIkinciAd()+"" + m.getIkinciSoyad());
                   }else{
                       yeniGelir.setMusteriAdSoyad(m.getAd()+ "" + m.getSoyad());
                   }
                    yeniGelir.setOdaNo(m.getOdaNo());
                    yeniGelir.setIslemTarihi(LocalDate.now().toString());
                    yeniGelir.setTelefon(m.getTelefon());
                    yeniGelir.setTcNo(m.getTcNo());

                    gelirGiderService.gelirEkle(yeniGelir);
                } catch (Exception e) {
                    System.out.println("Gelir tablosuna yazarken hata oluştu.");
                    e.printStackTrace();
                }

                if (m.getOdaNo() != null) {
                    odaService.odaDurumGuncelle(m.getOdaNo(), "BOS", null);
                }

                musteriService.musteriSil(id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/musteri/liste";
    }

    @GetMapping("/musteri/fatura/{id}")
    public String faturaGoster(@PathVariable("id") Long id, Model model) {
        Musteri musteri = musteriService.findById(id);

        if (musteri != null) {
            // Giriş tarihini alıyoruz
            LocalDate giris = musteri.getGirisTarihi();

            // Çıkış Tarihi = Giriş Tarihi + Kalınacak Gün Sayısı
            int gunSayisi = (musteri.getGunSayisi() != null) ? musteri.getGunSayisi() : 1;
            LocalDate cikis = giris.plusDays(gunSayisi);

            // Ücret bilgilerini modelden güvenli bir şekilde alıyoruz
            double gunlukUcret = (musteri.getGunlukUcret() != null) ? musteri.getGunlukUcret() : 0.0;
            double toplamTutar = (musteri.getToplamUcret() != null) ? musteri.getToplamUcret() : (gunlukUcret * gunSayisi);

            // Thymeleaf sayfasına verileri gönderiyoruz
            model.addAttribute("m", musteri);
            model.addAttribute("girisTarihi", giris);
            model.addAttribute("cikisTarihi", cikis);
            model.addAttribute("kalanGun", gunSayisi);
            model.addAttribute("gunlukUcret", gunlukUcret);
            model.addAttribute("toplamTutar", toplamTutar);

            return "fatura";
        }

        return "redirect:/musteri/liste";
    }

}