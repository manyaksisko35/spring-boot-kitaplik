package com.ogrenci.kitaplik.controller;

import com.ogrenci.kitaplik.model.Kitap;
import com.ogrenci.kitaplik.service.KitapService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/kitaplar")
public class KitapController {

    private final KitapService service;

    public KitapController(KitapService service) {
        this.service = service;
    }

    // GET /api/kitaplar  veya  /api/kitaplar?yazar=orhan
    @GetMapping
    public List<Kitap> listele(@RequestParam(required = false) String yazar) {
        if (yazar != null && !yazar.isBlank()) {
            return service.yazaraGore(yazar);
        }
        return service.hepsi();
    }

    @GetMapping("/{id}")
    public Kitap getir(@PathVariable Long id) {
        return service.bul(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Kitap ekle(@Valid @RequestBody Kitap kitap) {
        return service.ekle(kitap);
    }

    @PutMapping("/{id}")
    public Kitap guncelle(@PathVariable Long id, @Valid @RequestBody Kitap kitap) {
        return service.guncelle(id, kitap);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }

    // Bulunamayan kayıtta 500 yerine 404 dönsün
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> bulunamadi(NoSuchElementException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("hata", e.getMessage()));
    }

    // @Valid hatalarını okunabilir şekilde döndür
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> gecersiz(MethodArgumentNotValidException e) {
        String mesaj = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getDefaultMessage())
                .findFirst()
                .orElse("Geçersiz veri");
        return ResponseEntity.badRequest().body(Map.of("hata", mesaj));
    }
}
