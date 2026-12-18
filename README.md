# Portofolio Web Spring Boot

Website portofolio pribadi berbasis Spring Boot, Thymeleaf, dan REST API dengan tema retro 8-bit.

**Identitas:**
- Nama: Ahmad Rifansyah Harahap
- NIM: 202515013
- Program Studi: Teknologi Rekayasa Perangkat Lunak
- Kampus: Politeknik Kelapa Sawit Citra Widya Edukasi

## Prasyarat

- Java 21 (JDK 21)
- HTTPie CLI (`http --version`) untuk pengujian endpoint

## Cara Menjalankan Aplikasi

1. Masuk ke folder proyek:
   ```bash
   cd portofolio-springboot
   ```
2. Jalankan aplikasi dengan Maven Wrapper:
   - Windows:
     ```powershell
     .\mvnw.cmd spring-boot:run
     ```
   - Linux/macOS:
     ```bash
     ./mvnw spring-boot:run
     ```
3. Buka browser dan akses:
   `http://localhost:8080`

## Daftar Endpoint

| Metode | Endpoint | Fungsi | Status |
|---|---|---|---|
| GET | `/` | Halaman HTML portofolio | 200 |
| GET | `/api/profile` | Data profil | 200 |
| GET | `/api/skills` | Daftar keahlian | 200 |
| GET | `/api/projects` | Daftar proyek | 200 |
| GET | `/api/projects/{id}` | Detail satu proyek | 200 / 404 |
| POST | `/api/projects` | Tambah proyek | 201 / 400 |
| PUT | `/api/projects/{id}` | Ubah proyek | 200 / 404 |
| DELETE | `/api/projects/{id}` | Hapus proyek | 204 / 404 |
| POST | `/api/contact` | Kirim pesan kontak | 201 / 400 |

## Contoh Pengujian dengan HTTPie

```bash
http --print=hb GET :8080/
http GET :8080/api/profile
http GET :8080/api/skills
http GET :8080/api/projects
http GET :8080/api/projects/1
http POST :8080/api/projects judul="Sistem Absensi" deskripsi="Absensi berbasis web" teknologi="Spring Boot"
http PUT :8080/api/projects/1 judul="Judul Baru" deskripsi="Diperbarui" teknologi="Java"
http DELETE :8080/api/projects/1
http POST :8080/api/contact nama="Budi" email="budi@example.com" pesan="Halo"
http GET :8080/api/projects/999
http POST :8080/api/contact nama="" email="salah" pesan=""
```

## Catatan Penggantian Data

- Foto profil: simpan file foto (misalnya `foto.jpg`) ke `src/main/resources/static/img/` lalu ubah `"/img/avatar.svg"` di `PortfolioService.java` menjadi `"/img/foto.jpg"`.
- Link GitHub: ubah `"https://github.com/username"` di `PortfolioService.java` dengan alamat repositori GitHub kamu.

## Sumber

- Kerangka proyek dibuat melalui [start.spring.io](https://start.spring.io)
- Pembuatan kode awal dan styling dibantu oleh AI (Antigravity / Gemini)
