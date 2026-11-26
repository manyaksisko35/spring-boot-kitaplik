package com.ogrenci.kitaplik;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// testte gercek dosyaya degil bellekteki veritabanina yaziyoruz
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:testdb")
@AutoConfigureMockMvc
class KitapControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void kitapEkleyipGeriOkuyabiliyorum() throws Exception {
        String json = """
                {"ad":"Tutunamayanlar","yazar":"Oğuz Atay","sayfaSayisi":724,"okundu":true,"puan":5}
                """;

        mvc.perform(post("/api/kitaplar").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());

        mvc.perform(get("/api/kitaplar").param("yazar", "atay"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].ad").value("Tutunamayanlar"));
    }

    @Test
    void bosAdlaKayitReddediliyor() throws Exception {
        mvc.perform(post("/api/kitaplar").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"ad\":\"\",\"yazar\":\"x\",\"sayfaSayisi\":10}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.hata").value("Kitap adı boş olamaz"));
    }

    @Test
    void olmayanKitap404() throws Exception {
        mvc.perform(get("/api/kitaplar/9999")).andExpect(status().isNotFound());
    }
}
