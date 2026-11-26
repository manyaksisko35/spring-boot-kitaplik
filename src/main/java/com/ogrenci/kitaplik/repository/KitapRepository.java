package com.ogrenci.kitaplik.repository;

import com.ogrenci.kitaplik.model.Kitap;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KitapRepository extends JpaRepository<Kitap, Long> {

    // Spring Data metot adından sorguyu kendisi çıkarıyor
    List<Kitap> findByYazarContainingIgnoreCase(String yazar);

    List<Kitap> findByOkundu(boolean okundu);
}
