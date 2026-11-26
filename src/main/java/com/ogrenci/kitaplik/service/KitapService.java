package com.ogrenci.kitaplik.service;

import com.ogrenci.kitaplik.model.Kitap;
import com.ogrenci.kitaplik.repository.KitapRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class KitapService {

    private final KitapRepository repo;

    public KitapService(KitapRepository repo) {
        this.repo = repo;
    }

    public List<Kitap> hepsi() {
        return repo.findAll();
    }

    public Kitap bul(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException(id + " numaralı kitap yok"));
    }

    public List<Kitap> yazaraGore(String yazar) {
        return repo.findByYazarContainingIgnoreCase(yazar);
    }

    public Kitap ekle(Kitap kitap) {
        kitap.setId(null); // istemci id gönderse bile yeni kayıt açılsın
        if (!kitap.isOkundu()) {
            kitap.setPuan(0); // okunmamış kitaba puan vermek mantıksız
        }
        return repo.save(kitap);
    }

    public Kitap guncelle(Long id, Kitap yeni) {
        Kitap eski = bul(id);
        eski.setAd(yeni.getAd());
        eski.setYazar(yeni.getYazar());
        eski.setSayfaSayisi(yeni.getSayfaSayisi());
        eski.setOkundu(yeni.isOkundu());
        eski.setPuan(yeni.isOkundu() ? yeni.getPuan() : 0);
        return repo.save(eski);
    }

    public void sil(Long id) {
        if (!repo.existsById(id)) {
            throw new NoSuchElementException(id + " numaralı kitap yok");
        }
        repo.deleteById(id);
    }
}
