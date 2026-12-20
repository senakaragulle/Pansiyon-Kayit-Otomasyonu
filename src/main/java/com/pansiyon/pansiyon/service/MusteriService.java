package com.pansiyon.pansiyon.service;

import com.pansiyon.pansiyon.model.Musteri;
import com.pansiyon.pansiyon.repository.MusteriRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class MusteriService {

    @Autowired
    private MusteriRepository musteriRepository;

    @Transactional
    public void musteriKaydet(Musteri musteri) {
        musteriRepository.save(musteri);
    }
    public List<Musteri> tumMusterileriGetir() {
        return musteriRepository.findAll();
    }
    @Transactional
    public void musteriSil(Long id) {
        musteriRepository.deleteById(id);
    }

    public Musteri findById(Long id) {
        return musteriRepository.findById(id).orElse(null);
    }
}