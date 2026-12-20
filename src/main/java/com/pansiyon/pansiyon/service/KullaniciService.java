package com.pansiyon.pansiyon.service;

import com.pansiyon.pansiyon.model.Kullanici;
import com.pansiyon.pansiyon.repository.KullaniciRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class KullaniciService {

    @Autowired
    private KullaniciRepository kullaniciRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public void kaydet(Kullanici kullanici) {

                kullanici.setSifre(passwordEncoder.encode(kullanici.getSifre()));
                kullaniciRepository.save(kullanici);
    }

    public long count(){
        return kullaniciRepository.count();
    }
}