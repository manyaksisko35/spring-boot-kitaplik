package com.ogrenci.kitaplik.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

@Entity
@Table(name = "kitaplar")
public class Kitap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Kitap adı boş olamaz")
    private String ad;

    @NotBlank(message = "Yazar boş olamaz")
    private String yazar;

    @Min(value = 1, message = "Sayfa sayısı en az 1 olmalı")
    private int sayfaSayisi;

    // 1-5 arası, okunmadıysa 0 kalabilir
    @Min(0)
    @Max(5)
    private int puan;

    private boolean okundu;

    private LocalDate eklenmeTarihi;

    public Kitap() {
    }

    public Kitap(String ad, String yazar, int sayfaSayisi) {
        this.ad = ad;
        this.yazar = yazar;
        this.sayfaSayisi = sayfaSayisi;
    }

    @PrePersist
    void tarihVer() {
        if (eklenmeTarihi == null) {
            eklenmeTarihi = LocalDate.now();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getYazar() { return yazar; }
    public void setYazar(String yazar) { this.yazar = yazar; }

    public int getSayfaSayisi() { return sayfaSayisi; }
    public void setSayfaSayisi(int sayfaSayisi) { this.sayfaSayisi = sayfaSayisi; }

    public int getPuan() { return puan; }
    public void setPuan(int puan) { this.puan = puan; }

    public boolean isOkundu() { return okundu; }
    public void setOkundu(boolean okundu) { this.okundu = okundu; }

    public LocalDate getEklenmeTarihi() { return eklenmeTarihi; }
    public void setEklenmeTarihi(LocalDate eklenmeTarihi) { this.eklenmeTarihi = eklenmeTarihi; }
}
