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

**Link Google Docs TP19:** Belum ditambahkan.
