# GlowWise: Aplikasi Identifikasi Masalah Kulit Wajah, Rekomendasi Kandungan Skincare, dan Jadwal Perawatan Harian Berbasis Jetpack Compose

Proyek Akhir Praktikum Pengembangan Aplikasi Mobile (PAM) 2026  
Program Studi Teknologi Informasi, Fakultas Teknik  
Universitas Muhammadiyah Yogyakarta  

---

## Identitas Mahasiswa

- **Nama:** Ayuningtyas Dyah Septiani
- **NIM:** 20240140255
- **Kelas:** E
- **Tema:** Kesehatan

---

## Fitur Aplikasi

- [x] **Authentication**  
  Implementasi login, registrasi, dan sistem autentikasi JWT (*Access Token* dan *Refresh Token*).

- [x] **Authorization**  
  Pemisahan hak akses antarmuka (*role-based UI*) untuk peran Admin dan User.

- [x] **Navigasi & Routing**  
  Navigasi multi-halaman berbasis deklaratif menggunakan Jetpack Compose Navigation (`NavHost` dan `NavController`).

- [x] **State Management**  
  Penerapan arsitektur MVVM murni menggunakan `ViewModel` dan `StateFlow`.

- [x] **Tabel / Data**  
  Penggunaan 5 entitas data relasional yang saling terhubung: `skin_scans`, `skincare_ingredients`, `skincare_products`, `daily_routines`, dan `product_reviews`.

- [x] **Features (CRUDS)**  
  Penyediaan 5 fitur utama dengan fungsi CRUDS lengkap (Create, Read, Update, Delete, Search):
  1. Riwayat Scan Kulit
  2. Master Bahan Aktif
  3. Katalog Produk Skincare
  4. Rutinitas Harian (AM/PM)
  5. Ulasan & Evaluasi Produk Skincare (Product Reviews)

- [x] **REST API Integration**  
  Integrasi layanan eksternal YouCam Skin Analysis API via Retrofit untuk analisis kondisi kulit wajah.

- [x] **Database**  
  Penyimpanan data terpusat menggunakan PostgreSQL via REST API backend (tanpa library Room).

- [x] **File Storage**  
  Penyimpanan dan pembacaan berkas PDF lokal untuk export serta preview laporan riwayat kulit secara offline.

- [x] **UI / UX**  
  Desain antarmuka 100% menggunakan Jetpack Compose Material 3.

---

## Logbook Progres Proyek

Berikut adalah linimasa pengembangan proyek **GlowWise** berdasarkan riwayat pengerjaan dan *commit* GitHub:

### Minggu 1 (9 November 2026 – 15 November 2026)

*Fokus: Analisis Permasalahan, Riset Arsitektur Sistem & Draf Awal SRS Bab 1*

- *Jumat, 13 November 2026*
  - Melakukan analisis permasalahan dan perumusan ruang lingkup aplikasi **GlowWise**:
    - **Identifikasi Masalah:** Analisis risiko iritasi kulit akibat kombinasi bahan aktif kosmetik yang kontraindikatif (*ingredients conflict*) serta kebutuhan pengguna awam dan admin katalog.
    - **Pemetaan 7 Fitur Utama:** Perumusan ruang lingkup fitur Autentikasi, Scan Wajah, Bahan Aktif & *Conflict Checker*, Katalog Produk, Jadwal Rutinitas AM/PM, Ulasan Produk, dan Ekspor PDF Lokal.
- *Sabtu, 14 November 2026*
  - Melakukan riset batasan teknis arsitektur dan penyusunan draf awal **SRS Bab 1**:
    - **Batasan Teknis:** 100% Jetpack Compose tanpa XML, pola MVVM (`ViewModel` + `StateFlow`), PostgreSQL terpusat via REST API tanpa Room, JWT *Access/Refresh Token* untuk multi-role Admin & User, integrasi YouCam Skin Analysis API, serta Android *Scoped Storage*.
    - **Draf SRS Bab 1:** Penyusunan pendahuluan (*Purpose*), konvensi penulisan, ruang lingkup proyek, dan glosarium istilah awal.

### Minggu 2 (16 November 2026 – 22 November 2026)

*Fokus: Penyusunan Dokumen SRS Lengkap, Pemodelan UML & Basis Data, serta Inisialisasi Proyek Android*

- *Senin, 16 November 2026*
  - Penyusunan draf **SRS Bab 2 (*Overall Description*)**:
    - Perumusan perspektif produk *client-server*, pemetaan 7 fitur sistem (`SF-01` s.d. `SF-07`), karakteristik kelas pengguna Admin dan User, lingkungan operasi Android, serta batasan desain dan asumsi API eksternal.
- *Kamis, 19 November 2026*
  - Inisialisasi repositori GitHub, dokumentasi proyek & penyusunan **SRS Bab 1–3** (`f9b1a09`, `1f8892e`, `8adcc8c`, `4f1a185`):
    - **Repositori & Dokumentasi:** Inisialisasi repositori `0255_GlowWise`, konfigurasi `.gitignore`, serta penyusunan identitas mahasiswa dan daftar fitur aplikasi pada `README.md`.
    - **SRS Bab 1–3 & UML:** Penyusunan rincian kebutuhan fungsional (`FR-AUTH` hingga `FR-FILE`) serta pemodelan awal Use Case Diagram dan Flowchart sistem.
- *Jumat, 20 November 2026*
  - Finalisasi **SRS Bab 4–6, Appendix A–C & Pemodelan Basis Data** (`79f2041`):
    - **Bab 4–6 & Lampiran:** Penyusunan Antarmuka Eksternal Material 3, integrasi Retrofit/OkHttp & HTTPS JSON, Kebutuhan Non-Fungsional (NFR), Penafian Medis & Privasi Data, serta Appendix A–C (Glosarium, Model Analisis, Daftar Isu).
    - **Pemodelan Basis Data:** Penyusunan diagram konseptual ERD, fisikal Relasi Antar Tabel (RAT), dan Matriks Relasi.
- *Sabtu, 21 November 2026*
  - Inisialisasi proyek Android Studio berbasis **Jetpack Compose** (`9a53a07`):
    - **Struktur Proyek & Gradle:** Konfigurasi `build.gradle.kts`, `gradle/libs.versions.toml`, `gradle.properties`, dan `AndroidManifest.xml` pada package `com.example.a0255_glowwise`.
    - **Tema Material 3:** Penyiapan dasar tema antarmuka (`Color.kt`, `Theme.kt`, `Type.kt`) dan sumber daya aplikasi (`res/`).

### Minggu 3 (23 November 2026 – 29 November 2026)

*Fokus: Penyesuaian Entitas `product_reviews`, Pemisahan Diagram CRUDS Mandiri & Finalisasi SRS*

- *Rabu, 25 November 2026*
  - Penyesuaian spesifikasi entitas CRUDS ke-5 menjadi **`product_reviews`** (`2485ba1`):
    - Mengubah entitas ke-5 pada `README.md` dari `skin_progress_logs` menjadi `product_reviews` (Ulasan & Evaluasi Produk Skincare) agar selaras dengan 5 entitas utama (`skin_scans`, `skincare_ingredients`, `skincare_products`, `daily_routines`, `product_reviews`).
- *Kamis, 26 November 2026 – Sabtu, 28 November 2026*
  - Revisi menyeluruh pemodelan diagram SRS dan finalisasi dokumen `SRS_GlowWise.md` serta `SRS_GlowWise.docx`:
    - **Diagram CRUDS Mandiri (Revisi Asdos):** Pemisahan Flowchart dan Activity Diagram menjadi diagram mandiri per aksi CRUDS (*Create, Read, Update, Delete, Search*) untuk fitur `SF-01` s.d. `SF-07` dengan aturan satu titik akhir (`Selesai`/`stop`).
    - **Pembaruan ERD & RAT (6 Tabel):** Memasukkan entitas `product_reviews` dan memperjelas relasi antar tabel (`users`, `skin_scans`, `skincare_ingredients`, `skincare_products`, `daily_routines`, `product_reviews`) beserta aturan integritas referensial (`ON DELETE CASCADE` dan `ON DELETE RESTRICT`).
    - **Finalisasi Dokumen SRS:** Penyelarasan seluruh Bab 1–6 dan Lampiran A–C beserta tabel matriks kebutuhan fungsional ke dalam dokumen siap pakai.

### Minggu 4 (30 November 2026 – 6 Desember 2026)

*Fokus: Audit & Penyempurnaan Dokumen SRS Final, Diagram Use Case, Kamus Data & ERD Crow's Foot*

- *Jumat, 4 Desember 2026*
  - **Penyelarasan SRS & Pembaruan Use Case Diagram:**
    - **Bab 1 & Bab 2:** Penyelarasan konvensi penulisan, ruang lingkup, serta pembaruan daftar fitur dan hak akses untuk entitas `product_reviews`.
    - **Use Case Diagram:** Perbaikan tata letak diagram Use Case (`SF-01A` s.d. `SF-07`), penghapusan ketergantungan eksternal berlebih, serta penyesuaian arah relasi `<<include>>` dan `<<extend>>` (`Login` → `Logout`).
- *Jumat, 4 Desember 2026 – Sabtu, 5 Desember 2026*
  - **Finalisasi SRS GlowWise & Pembaruan Pemodelan Basis Data:**
    - **Bab 3–6 & Appendix B:** Penyempurnaan seluruh diagram CRUDS (`SF-01` s.d. `SF-07` termasuk aksi `Delete` PDF Lokal), pembersihan placeholder, perbaikan **Tabel Matriks RAT (6 relasi)**, serta penambahan **6 Tabel Struktur/Kamus Data** PostgreSQL.
    - **Pembaruan ERD & Daftar Isi:** Pembaruan ERD Notasi Chen dengan tanda hubung kaki gagak (`||` dan `o<`) serta pembaruan nomor halaman Daftar Isi (TOC).
- *Sabtu, 5 Desember 2026*
  - **Inisialisasi & Penyelesaian Backend REST API (`0255_API_GlowWise`)** (`ecdd7f8`, `ecc9b7f`, `feaf233`, `4fb7acb`, `0bc1fdc`, `90bf0ef`, `e7e8be7`, `ca68917`, `a32b361`, `979a1de`, `745a982`):
    - **Database PostgreSQL & Seeder:** Pembuatan database `glowwise_db`, skema DDL 6 tabel relasional (`users`, `skincare_ingredients`, `skincare_products`, `skin_scans`, `daily_routines`, `product_reviews`), serta skrip data awal (`seed.sql`) untuk akun Admin, master bahan aktif, dan katalog produk.
    - **Modul Auth & Seluruh Endpoint CRUDS:** Implementasi otentikasi JWT (*Access* & *Refresh Token*), RBAC (`user` & `admin`), `bcrypt`, pembaruan profil & daftar pengguna (`SF-01`), CRUDS Bahan Aktif & *Conflict Checker* (`/api/ingredients`), Katalog Produk (`/api/products`), Jadwal Rutinitas AM/PM (`/api/routines`), Ulasan & Rating Produk (`/api/reviews`), serta Scan Wajah & integrasi *YouCam Skin Analysis API* (`/api/skin-scan`).

### Minggu 5 (7 Desember 2026 – 13 Desember 2026)

*Fokus: Setup Pondasi Frontend Android (Gradle, Resources, Network & MVVM) serta Implementasi Modul Otentikasi (`SF-01`)*

- *Jumat, 11 Desember 2026*
  - **Setup Pondasi Frontend & Layer Data Otentikasi** (`261eea4`, `8c85a51`, `8d16f96`, `ad7ff24`, `3885a30`, `e7d618c`, `043f625`, `a15316c`, `6b42465`):
    - **Konfigurasi & Resources:** Penambahan dependensi Navigation Compose, MVVM ViewModel, Retrofit2, OkHttp3, Coil, dan Security Crypto pada `build.gradle.kts`, izin Internet/Kamera pada `AndroidManifest.xml`, serta standarisasi `strings.xml` dan `dimens.xml`.
    - **Network & Keamanan JWT:** Implementasi `TokenManager` (`EncryptedSharedPreferences`), `AuthModels`, `ApiService`, `RetrofitClient`, `AuthRepository`, dan `AuthViewModel` (`StateFlow` & validasi input).
  - **Implementasi Rute Navigasi & UI Otentikasi (`SF-01`)** (`7b27cbe`, `ccccaeb`, `7b8eaaa`, `2e11935`, `2486c2c`, `daaf990`, `08099fa`, `235f22a`, `fe8d5a0`):
    - **Rute & Layar Compose:** Pemisahan rute `DestinasiLogin`, `DestinasiRegister`, dan `DestinasiBeranda`, serta pembuatan `LoginScreen`, `RegisterScreen`, dan `BerandaScreen` berbasis peran (`Admin` & `User`).
    - **Navigasi Utama:** Konfigurasi `PetaNavigasi` (*NavHost* Jetpack Compose) dan integrasi ke `MainActivity`.
- *Sabtu, 12 Desember 2026*
  - **Penyelarasan Registrasi & Implementasi Modul Bahan Aktif (`SF-03`)** (`84237c1`, `944aa01`, `b22bba2`, `8999fc5`):
    - **Penyesuaian Form Registrasi (`SF-01A`):** Menghapus kolom input opsional Jenis Kulit pada `RegisterScreen` agar selaras dengan alur SRS (diisi otomatis melalui fitur Skin Scan).
    - **Layer Data & ViewModel Bahan Aktif:** Menambahkan `IngredientModels`, endpoint CRUDS & *Conflict Checker* pada `ApiService`, `IngredientRepository`, serta `IngredientViewModel`.
    - **Antarmuka & Navigasi Bahan Aktif:** Mengimplementasikan `DestinasiBahan`, `BahanScreen` (pencarian bahan, pemilihan bahan untuk cek konflik, serta tombol Tambah/Edit/Hapus khusus peran `admin`), dan menghubungkannya ke `BerandaScreen` melalui `PetaNavigasi`.

### Minggu 6 (14 Desember 2026 – 20 Desember 2026)

*Fokus: Implementasi Modul Katalog Produk (`SF-04`), Jadwal Rutinitas (`SF-05`), Ulasan Produk (`SF-06`), Scan Wajah (`SF-02`), serta Ekspor PDF Lokal (`SF-07`)*

- *Senin, 14 Desember 2026*
  - **Implementasi Katalog Produk Skincare (`SF-04`)** (`5c78c9c`, `7041d31`, `0c4a0eb`, `c91b44d`):
    - **Layer Data & ViewModel:** Penambahan `ProductModels`, endpoint `/api/products` pada `ApiService`, `ProductRepository`, dan `ProductViewModel`.
    - **UI & Navigasi:** Pembuatan `DestinasiProduk` dan `ProdukScreen` (pencarian produk/merk, filter chip kategori, serta aksi Tambah/Edit/Hapus khusus `admin`).
  - **Implementasi Jadwal Rutinitas AM/PM (`SF-05`)** (`8b00a14`, `67a0519`, `2552e2c`, `d1ad931`):
    - **Layer Data & UI:** Penambahan `RoutineModels`, endpoint `/api/routines`, `RoutineRepository`, `RoutineViewModel`, `DestinasiRutinitas`, dan `RutinitasScreen` (filter `AM/PM`, checklist status selesai, tambah & hapus jadwal).
  - **Implementasi Ulasan & Rating Produk (`SF-06`)** (`d3162f8`, `9ecdfd2`, `43deede`):
    - **Layer Data & UI:** Penambahan `ReviewModels`, `ReviewRepository`, `ReviewViewModel`, `DestinasiUlasan`, dan `UlasanScreen` (tampilan rata-rata rating, tulis ulasan, dan hapus ulasan).
  - **Implementasi Scan Wajah (`SF-02`), Ekspor PDF (`SF-07`), & Integrasi Navigasi** (`9c1c144`, `75cd46e`, `fd3e32f`, `e5d6820`, `2cf47b8`, `41d8b84`):
    - **Scan Wajah & PDF Lokal:** Penambahan `SkinScanModels`, `SkinScanRepository`, `SkinScanViewModel`, `PdfHelper` (ekspor & hapus PDF lokal), `DestinasiScan`, dan `ScanScreen`.
    - **Navigasi Utama:** Penghubungan seluruh fitur (`SF-02` s.d. `SF-07`) pada `BerandaScreen`, `PetaNavigasi`, dan `MainActivity`.
- *Sabtu, 19 Desember 2026*
  - **Penambahan Akses Kamera (Selfie) pada Scan Wajah (`SF-02`)** (`adf9273`):
    - **Kamera & Galeri:** Penambahan tombol **Kamera (Selfie)** menggunakan `ActivityResultContracts.TakePicturePreview()` pada `ScanScreen` berdampingan dengan pemilih galeri agar selaras dengan spesifikasi perangkat keras di SRS.

