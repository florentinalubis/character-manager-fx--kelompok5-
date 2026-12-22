# Character Manager FX v0.7 — Kelompok 5

Aplikasi **Character Manager** merupakan aplikasi desktop untuk mengelola koleksi karakter RPG. Proyek ini dikembangkan menggunakan JavaFX dan FXML dengan menerapkan pola arsitektur **Model–View–Controller (MVC)**.

**Informasi Proyek**

- Mata Kuliah: Java Visual
- Program Studi: Sistem Informasi
- Universitas: Universitas Prima Indonesia (UNPRI)
- Versi: v0.7

## 1. Anggota dan Pembagian Tugas

| Nama | NIM | Peran | Username GitHub | Branch |
|---|---|---|---|---|
| Florentina Lubis | 253303621213 | Controller Manager | florentinalubis | feature/controller |
| Keysi Permata Sari | 253303621228 | View Manager | kesipermatasari2023 | feature/view |
| Putri Celandy Br Bangun | 253303621231 | Model Manager | selandibangun214 | feature/model |

## 2. Teknologi yang Digunakan

- Java JDK 25
- JavaFX
- FXML
- Apache Maven
- Visual Studio Code
- Git dan GitHub

## 3. Fitur Aplikasi

1. Menambahkan karakter baru.
2. Memilih tipe karakter WARRIOR, MAGE, dan ARCHER.
3. Memvalidasi nama karakter.
4. Memvalidasi level karakter.
5. Mencegah penambahan nama karakter yang sama.
6. Menampilkan daftar karakter.
7. Menghapus karakter.
8. Mengosongkan formulir menggunakan tombol Reset.
9. Menampilkan jumlah karakter.
10. Menghitung rata-rata level karakter.
11. Menampilkan informasi ketika daftar karakter masih kosong.

## 4. Cara Menjalankan Aplikasi

### Persyaratan

Pastikan komputer sudah memiliki:
- JDK 25
- Apache Maven
- Git

### Clone Repository

```bash
git clone https://github.com/florentinalubis/character-manager-fx--kelompok5-.git
```

### Masuk ke Folder Proyek

```bash
cd character-manager-fx--kelompok5-
```

### Menjalankan Aplikasi

```bash
mvn javafx:run
```

### Memeriksa Kompilasi

```bash
mvn clean compile
```

## 5. Struktur Project

```text
character-manager-fx--kelompok5-/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── unpri/
│       │           └── charactermanager/
│       │               ├── CharacterManagerApp.java
│       │               │
│       │               ├── controller/
│       │               │   └── CharacterController.java
│       │               │
│       │               └── model/
│       │                   ├── Character.java
│       │                   ├── CharacterManager.java
│       │                   └── CharacterType.java
│       │
│       └── resources/
│           └── com/
│               └── charactermanager/
│                   └── view/
│                       └── CharacterView.fxml
│
├── .gitignore
├── pom.xml
├── CONTRACT.md
├── README.md
├── tampilan_awal.png
├── tambah_karakter.png
├── validasi.png
└── duplikat.png
```

## 6. Alur Arsitektur MVC

Aplikasi menggunakan pola Model–View–Controller (MVC).

```text
Pengguna
   |
   v
VIEW (CharacterView.fxml)
   |
   v
CONTROLLER (CharacterController)
   |
   v
MODEL (Character dan CharacterManager)
   |
   v
Data karakter diperbarui
   |
   v
Controller memperbarui tampilan
```

Penjelasan:

- **Model:** Mengelola data karakter dan aturan aplikasi.
- **View:** Menampilkan formulir, tombol, daftar karakter, dan statistik.
- **Controller:** Menghubungkan View dengan Model serta menangani tindakan pengguna.

## 7. Aturan Validasi

| Bagian | Aturan |
|---|---|
| Nama karakter | Tidak boleh kosong |
| Panjang nama | Maksimal 20 karakter |
| Nama duplikat | Tidak diperbolehkan |
| Tipe karakter | Wajib dipilih |
| Level karakter | 1 sampai 99 |
| Level MAGE | Maksimal 60 |
| Jumlah karakter | Maksimal 20 |

## 8. Screenshot Aplikasi

### Tampilan Awal

![Tampilan Awal Aplikasi](tampilan_awal.png)

### Menambahkan Karakter

![Menambahkan Karakter](tambah_karakter.png)

### Validasi Input

![Validasi Input](validasi.png)

### Validasi Nama Duplikat

![Validasi Nama Duplikat](duplikat.png)

## 9. Link Google Docs Analisis Individu

Berikut adalah tiga dokumen analisis individu anggota kelompok:

1. **Analisis Model Manager – Putri Celandy Br Bangun**

   [Buka Google Docs Analisis Model Manager](https://docs.google.com/document/d/1K8kgaIjMNH0PcSYYITKtkDfpLXVQbjjx6-5clKD-kxE/edit?usp=sharing)

2. **Analisis View Manager – Keysi Permata Sari**

   [Buka Google Docs Analisis View Manager](https://docs.google.com/document/d/1_VhcjzUqpT6gOt4NJIZ3tjyi0fXY7RDVKjrLjsYgzrc/edit?usp=sharing)

3. **Analisis Controller Manager – Florentina Lubis**

   [Buka Google Docs Analisis Controller Manager](https://docs.google.com/document/d/1plG5FZLAc3xtg7EvzmRqIe4K9HakqLjhtW1BF2ZfbvU/edit?usp=sharing)

## 10. Repository dan Versi

Repository GitHub:

https://github.com/florentinalubis/character-manager-fx--kelompok5-.git

Branch utama: `main`

Tag versi: `v0.7`

## 11. Kesimpulan

Proyek Character Manager FX v0.7 menerapkan pola arsitektur MVC untuk memisahkan pengelolaan data, tampilan, dan pengendalian aplikasi. Melalui pembagian tugas Model Manager, View Manager, dan Controller Manager, setiap anggota kelompok bertanggung jawab terhadap bagian masing-masing.

Penggunaan JavaFX, FXML, Maven, Git, dan GitHub membantu proses pengembangan serta integrasi aplikasi secara terstruktur. Dokumentasi README.md dan CONTRACT.md digunakan sebagai panduan proyek dan kesepakatan integrasi antaranggota.

---

## 12. TP19 — Sprint #8: Event Handling

Sprint #8 melanjutkan aplikasi Sprint #7 dengan menambahkan interaksi JavaFX tanpa mengubah konsep desain utama.

### Fitur Sprint #8

1. **Name counter:** ChangeListener pada `nameField.textProperty()` memperbarui jumlah karakter `n/20`, menonaktifkan Save saat nama kosong, dan membersihkan pesan error saat pengguna mengetik.
2. **Reset form:** `resetForm()` dipanggil setelah penyimpanan berhasil dan saat tombol Escape ditekan pada field nama.
3. **Filter tipe:** ComboBox filter menyediakan All, WARRIOR, MAGE, dan ARCHER. Controller meminta hasil penyaringan melalui `CharacterManager.findByType()`.
4. **Card hover dan selection:** kartu memiliki state normal, hover, dan selected. Klik kartu memilihnya; klik lagi membatalkan pilihan.
5. **Delete terpilih:** tombol DELETE pada kartu hanya aktif ketika kartu tersebut dipilih. Penghapusan dilakukan melalui `CharacterManager.removeCharacter(String)`.
6. **Double-click:** klik dua kali pada kartu menyalin nama karakter ke form dan memindahkan fokus ke field nama.
7. **Custom behavior:** menekan Enter pada field level menjalankan proses Save, sehingga pengguna dapat menyimpan form melalui keyboard.

### Peta Event Handler

| Source | Event / Property | Handler | Tanggung jawab |
|---|---|---|---|
| saveButton | ActionEvent / FXML onAction | `handleSave()` | Validasi dan simpan karakter |
| nameField | textProperty | ChangeListener | Counter, status Save, hapus error |
| nameField | KeyEvent / onKeyPressed | `handleNameKey()` | Escape mereset form |
| filterCombo | ActionEvent / FXML onAction | `handleFilter()` | Meminta filter dari Model |
| kartu karakter | MouseEvent / setOnMouseClicked | `handleCardClick()` | Pilih, batalkan, atau double-click |
| kartu karakter | MouseEvent / setOnMouseEntered | lambda handler | Efek hover |
| kartu karakter | MouseEvent / setOnMouseExited | lambda handler | Kembali ke state normal |
| tombol DELETE | ActionEvent / setOnAction | `deleteSelectedCharacter()` | Hapus karakter terpilih |
| levelField | ActionEvent / setOnAction | `handleSave()` | Custom shortcut Enter untuk Save |

### Matriks Pengujian TP19

Kolom aktual di bawah sengaja ditandai menunggu uji lokal. Hasil pengujian harus diisi setelah aplikasi dijalankan; jangan mengubahnya menjadi Pass tanpa bukti.

| No. | Aksi | Hasil yang diharapkan | Hasil aktual | Konsep event |
|---:|---|---|---|---|
| 1 | Ketik satu karakter pada nama | Counter menjadi 1/20 | Menunggu uji lokal | ChangeListener |
| 2 | Ketik nama 20 karakter | Counter menjadi 20/20 | Menunggu uji lokal | ChangeListener |
| 3 | Kosongkan nama | Save nonaktif dan counter 0/20 | Menunggu uji lokal | ChangeListener |
| 4 | Ketik setelah pesan error muncul | Pesan error dibersihkan | Menunggu uji lokal | ChangeListener |
| 5 | Tekan Save dengan nama kosong | Data tidak disimpan | Menunggu uji lokal | ActionEvent |
| 6 | Isi nama, tipe, dan level valid lalu Save | Karakter ditambahkan dan form reset | Menunggu uji lokal | ActionEvent |
| 7 | Pilih filter WARRIOR | Hanya karakter Warrior tampil | Menunggu uji lokal | ActionEvent dan Model |
| 8 | Pilih filter All | Semua karakter tampil kembali | Menunggu uji lokal | ActionEvent |
| 9 | Klik kartu karakter | Kartu menjadi selected dan Delete aktif | Menunggu uji lokal | MouseEvent |
| 10 | Klik kartu yang sama sekali lagi | Pilihan dibatalkan dan Delete nonaktif | Menunggu uji lokal | MouseEvent |
| 11 | Arahkan pointer ke kartu yang tidak dipilih | Efek hover tampil | Menunggu uji lokal | MouseEvent |
| 12 | Arahkan pointer keluar dari kartu | Kartu kembali ke state normal | Menunggu uji lokal | MouseEvent |
| 13 | Double-click kartu | Nama masuk ke form dan fokus berpindah | Menunggu uji lokal | MouseEvent |
| 14 | Tekan Escape pada nameField | Form dikosongkan | Menunggu uji lokal | KeyEvent |
| 15 | Klik Delete pada kartu terpilih | Karakter dihapus melalui Model | Menunggu uji lokal | ActionEvent |
| 16 | Tekan Enter pada levelField | Proses Save dijalankan | Menunggu uji lokal | ActionEvent |
| 17 | Klik Delete pada kartu yang belum dipilih | Tombol tidak dapat digunakan | Menunggu uji lokal | State kontrol |
| 18 | Filter menghasilkan nol karakter | Empty state dan jumlah 0 dari total tampil | Menunggu uji lokal | ActionEvent |

### Regression Summary

- **Jumlah skenario:** 18.
- **Pass:** belum dapat ditentukan sebelum pengujian pada komputer lokal.
- **Fail:** belum dapat ditentukan sebelum pengujian pada komputer lokal.
- **Perbaikan kode:** deklarasi resource FXML ganda pada `CharacterManagerApp.java` telah dirapikan; method filter ditambahkan pada Model; handler interaksi Sprint #8 ditambahkan pada Controller dan FXML.
- **Catatan:** jalankan `mvn clean compile` dan `mvn javafx:run`, kemudian isi hasil aktual berdasarkan pengujian nyata.

### Empat Screenshot Bukti yang Harus Ditambahkan

Simpan screenshot hasil aplikasi yang benar-benar berjalan, lalu tautkan di bagian ini:

1. Counter nama aktif: `docs/screenshots/01-name-counter.png`.
2. Kartu sedang hover: `docs/screenshots/02-card-hover.png`.
3. Kartu selected dengan status pilihan: `docs/screenshots/03-card-selected.png`.
4. Filter aktif dan header `n dari total`: `docs/screenshots/04-active-filter.png`.

### Analisis Individu

Draf analisis enam topik TP19 (lebih dari 500 kata) tersedia pada:

`docs/TP19_ANALISIS_EVENT_HANDLING.md`

Salin isi dokumen tersebut ke Google Docs, beri judul `JavaVisual_TP19_253303621213_Florentina_Lubis`, atur akses **Anyone with the link — Viewer**, lalu tambahkan tautannya di sini setelah dokumen dibuat.

**Link Google Docs TP19:** Belum ditambahkan.
