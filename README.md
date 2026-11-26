# Kitaplık (MBP205 Proje Ödevi)

Okuduğum ve okuyacağım kitapları tutmak için yazdığım küçük bir Spring Boot uygulaması.
Veriler gömülü H2 veritabanına (`data/kitaplik.mv.db` dosyasına) kaydediliyor.

## Gerekenler

- JDK 17 veya üstü (ben OpenJDK 27 ile denedim)
- Maven kurmak şart değil, projede Maven Wrapper (`mvnw`) var

## Çalıştırma

Windows:

```
mvnw.cmd spring-boot:run
```

Linux / macOS:

```
./mvnw spring-boot:run
```

Sonra tarayıcıdan:

- Arayüz: http://localhost:8080
- H2 konsolu: http://localhost:8080/h2-console
  (JDBC URL: `jdbc:h2:file:./data/kitaplik`, kullanıcı: `sa`, şifre boş)

Testler için: `./mvnw test`

## API

| Metot  | Adres                         | Açıklama                    |
|--------|-------------------------------|-----------------------------|
| GET    | /api/kitaplar                 | Tüm kitaplar                |
| GET    | /api/kitaplar?yazar=ali       | Yazar adına göre arama      |
| GET    | /api/kitaplar/{id}            | Tek kitap                   |
| POST   | /api/kitaplar                 | Yeni kitap ekle             |
| PUT    | /api/kitaplar/{id}            | Kitabı güncelle             |
| DELETE | /api/kitaplar/{id}            | Kitabı sil                  |

Örnek POST gövdesi:

```json
{ "ad": "Kürk Mantolu Madonna", "yazar": "Sabahattin Ali", "sayfaSayisi": 160, "okundu": true, "puan": 4 }
```

## Klasör yapısı

```
src/main/java/com/ogrenci/kitaplik
├── KitaplikApplication.java   -> main metodu
├── controller/KitapController -> REST uç noktaları
├── service/KitapService       -> iş kuralları
├── repository/KitapRepository -> veritabanı erişimi (Spring Data JPA)
└── model/Kitap                -> tabloya karşılık gelen entity
src/main/resources
├── application.properties
└── static/index.html          -> basit arayüz
```
