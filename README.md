# character-manager-fx--kelompok5-
# Character Manager FX v0.7 — Kelompok 5

Aplikasi **Character Manager** merupakan aplikasi desktop untuk mengelola koleksi karakter RPG. Proyek ini dikembangkan menggunakan JavaFX dan FXML dengan menerapkan pola arsitektur Model–View–Controller (MVC).

Mata Kuliah: Java Visual  
Program Studi: Sistem Informasi  
Universitas: Universitas Prima Indonesia (UNPRI)

## 1. Anggota dan Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|---|---|---|---|---|
| Florentina Lubis | 253303621213 | Controller Manager | florentinalubis | feature/controller |
| Keysi Permata Sari | 253303621228 | View Manager | kesipermatasari2023 | feature/View |
| Putri Celandy Br Bangun | 253303621231 | Model Manager | selandibangun214 | feature/Model |

## 2. Teknologi

- Java JDK 25
- JavaFX
- FXML
- Apache Maven
- Visual Studio Code
- Git dan GitHub

## 3. Fitur Aplikasi

1. Menambahkan karakter baru.
2. Memilih tipe karakter WARRIOR, MAGE, dan ARCHER.
3. Memvalidasi nama dan level karakter.
4. Mencegah penambahan nama karakter yang sama.
5. Menampilkan daftar karakter.
6. Menghapus karakter.
7. Mengosongkan formulir menggunakan tombol Reset Form.
8. Menampilkan jumlah karakter.
9. Menghitung rata-rata level karakter.
10. Menampilkan informasi ketika daftar karakter masih kosong.

## 4. Cara Menjalankan Aplikasi

Clone repository:

```bash
git clone https://github.com/florentinalubis/character-manager-fx--kelompok5-.git
```

Masuk ke folder proyek:

```bash
cd character-manager-fx--kelompok5-
```

Jalankan aplikasi menggunakan Maven:

```bash
mvn javafx:run
```

Untuk memeriksa kompilasi:

```bash
mvn clean compile
```

Pastikan JDK dan Maven sudah terpasang pada komputer.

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
│       │               ├── controller/
│       │               │   └── CharacterController.java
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
|__ target
   |__ classes
   |__ generated-sources
   |__ maven-status
├── .gitignore
├── pom.xml
├── CONTRACT.md
└── README.md
```

## 6. Alur MVC

Proses ketika pengguna menambahkan karakter:

```text
View
  ↓
Pengguna mengisi formulir
  ↓
Controller.handleSave()
  ↓
Model membuat dan memvalidasi Character
  ↓
CharacterManager.addCharacter()
  ↓
Controller memperbarui daftar karakter
  ↓
View menampilkan karakter dan statistik terbaru
```

## 7. Aturan Validasi

| Validasi | Aturan |
|---|---|
| Nama karakter | Tidak boleh kosong |
| Panjang nama | Maksimal 20 karakter |
| Nama duplikat | Tidak diperbolehkan |
| Tipe karakter | Wajib dipilih |
| Level karakter | 1 sampai 99 |
| Level MAGE | Maksimal 60 |
| Jumlah karakter | Maksimal 20 |

## 8. Screenshot Aplikasi

Letakkan screenshot aplikasi pada folder `docs/`.

```text
docs/
├── 01 ![alt text](tampilan_awal.png)
├── 02 ![alt text](tambah_karakter.png)
├── 03 ![alt text](validasi.png.png)
└── 04 ![alt text](duplikat.png)
```

## 9. Link Google Docs Analisis

1. Analisis Model Manager:
   ["https://docs.google.com/document/d/1K8kgaIjMNH0PcSYYITKtkDfpLXVQbjjx6-5clKD-kxE/edit?usp=sharing"]

2. Analisis View Manager:
   ["https://docs.google.com/document/d/1_VhcjzUqpT6gOt4NJIZ3tjyi0fXY7RDVKjrLjsYgzrc/edit?usp=sharing"]

3. Analisis Controller Manager:
   ["https://docs.google.com/document/d/1plG5FZLAc3xtg7EvzmRqIe4K9HakqLjhtW1BF2ZfbvU/edit?usp=sharing"]