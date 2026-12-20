package com.pansiyon.pansiyon.service;

import com.pansiyon.pansiyon.model.GelirGider;
import com.pansiyon.pansiyon.repository.GelirGiderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GelirGiderService {


    @Autowired
    private GelirGiderRepository gelirGiderRepository;

    public void gelirEkle(GelirGider yeniGelir) {
        gelirGiderRepository.save(yeniGelir);
    }

    public List<GelirGider> tumGelirleriGetir() {
        return gelirGiderRepository.findAll();
    }
}