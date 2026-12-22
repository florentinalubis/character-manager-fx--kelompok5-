# Character Manager — Sprint #8 (TP19)

**Nama:** Florentina Lubis
**NIM:** 253303621213

## Deskripsi

Character Manager merupakan aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola data karakter. Pada Sprint #8 atau TP19, aplikasi dikembangkan dengan menambahkan event handling untuk meningkatkan interaksi pengguna, validasi form, pemfilteran karakter, dan pemilihan kartu karakter.

Aplikasi ini menerapkan pola Model–View–Controller (MVC) untuk memisahkan pengelolaan data, tampilan, dan logika interaksi.

## Teknologi

- Java
- JavaFX 21.0.2
- Maven
- FXML
- Git dan GitHub
- JDK 25

## Cara Menjalankan Aplikasi

Pastikan JDK dan Maven sudah terpasang.

Buka terminal pada folder utama project, kemudian jalankan:

```bash
mvn clean javafx:run
```

Main class:

`com.unpri.charactermanager.CharacterManagerApp`

## Implementasi TP19

### 1. Name Counter dan Validasi Nama

- Menggunakan ChangeListener pada nameField.
- Menampilkan jumlah karakter dengan format n/20.
- Tombol Simpan dinonaktifkan ketika nama kosong.
- Pesan kesalahan dibersihkan ketika pengguna mulai mengetik.

### 2. Reset Form dan Keyboard

- Method resetForm() digunakan untuk membersihkan form.
- Tombol Escape digunakan untuk mengosongkan form.
- Method handleNameKey() menangani event keyboard.

### 3. Hover, Select, dan Deselect Card

- setOnMouseEntered() digunakan untuk efek hover.
- setOnMouseExited() digunakan untuk mengembalikan tampilan kartu.
- setOnMouseClicked() digunakan untuk memilih atau membatalkan pilihan kartu.
- Kartu terpilih memiliki tampilan berbeda.

### 4. Filter Karakter

- Menggunakan filterCombo.
- Controller memanggil method findByType() pada Model.
- Header menampilkan jumlah karakter dengan format n dari total.
- handleFilter() menangani perubahan pilihan filter dan pemeriksaan nilai null.

### 5. Delete dan Double Click

- Tombol hapus aktif ketika kartu dipilih.
- Penghapusan karakter dilakukan melalui method removeCharacter(String) pada Model.
- Double-click kartu digunakan untuk menyalin nama karakter ke nameField.
- Controller tidak mengubah koleksi internal Model secara langsung.

### 6. Custom Behavior

**Custom behavior:** Double-click pada kartu karakter untuk menyalin nama karakter ke form.

**Event yang digunakan:** MouseEvent dengan pemeriksaan jumlah klik.

**Alasan penerapan MVC:**
- View menampilkan kartu karakter.
- Controller menangani event double-click dan mengisi form.
- Model tetap bertanggung jawab terhadap penyimpanan data karakter.

## Peta Handler

| Komponen | Event | Handler / Listener | Fungsi |
|---|---|---|---|
| saveButton | ActionEvent | handleSave() | Menyimpan karakter |
| nameField | Perubahan teks | ChangeListener | Menghitung karakter dan validasi |
| nameField | KeyEvent Escape | handleNameKey() | Membersihkan form |
| filterCombo | ActionEvent | handleFilter() | Memfilter karakter |
| Kartu karakter | Mouse Entered | setOnMouseEntered() | Efek hover |
| Kartu karakter | Mouse Exited | setOnMouseExited() | Mengembalikan tampilan |
| Kartu karakter | Mouse Clicked | setOnMouseClicked() | Memilih kartu |
| Kartu karakter | Double Click | Handler klik kartu | Menyalin nama ke form |
| Tombol hapus | ActionEvent | Handler delete | Menghapus karakter |
| Tombol reset | ActionEvent | handleReset() | Mereset form |

## Screenshot Implementasi

Tambahkan empat screenshot aktual berikut ke folder `screenshots`.

1. Name Counter aktif.
   ![alt text](Nama_Counter_Aktif.png)
2. Kartu karakter dalam keadaan hover.
   ![alt text](Kartu_Karakter.png)
3. Kartu karakter terpilih dengan detail status.
   ![alt text](Kartu_karakter_terpilih_dengan_detail_status.png)
4. Filter aktif dengan header n dari total.
   ![alt text](Filter_aktif_dengan_header_n_dari_total.png)

## Matriks Pengujian TP19

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual | Konsep Event |
|---|---|---|---|---|
| 1 | Membuka aplikasi | Tampilan utama muncul | Belum diuji | Application Start |
| 2 | Membiarkan nama kosong | Tombol Simpan nonaktif | Belum diuji | ChangeListener |
| 3 | Mengetik nama 5 karakter | Counter menunjukkan 5/20 | Belum diuji | ChangeListener |
| 4 | Mengetik nama sampai 20 karakter | Counter menunjukkan 20/20 | Belum diuji | ChangeListener |
| 5 | Mengetik lebih dari 20 karakter | Batas nama diterapkan | Belum diuji | Validation |
| 6 | Mengetik setelah muncul error | Pesan error dibersihkan | Belum diuji | ChangeListener |
| 7 | Menekan tombol Simpan dengan data valid | Karakter berhasil ditambahkan | Belum diuji | ActionEvent |
| 8 | Menekan tombol Simpan dengan data tidak valid | Pesan kesalahan ditampilkan | Belum diuji | ActionEvent |
| 9 | Menekan Escape | Form dikosongkan | Belum diuji | KeyEvent |
| 10 | Mengarahkan mouse ke kartu | Efek hover muncul | Belum diuji | MouseEvent |
| 11 | Mengarahkan mouse keluar dari kartu terpilih | Status terpilih tetap terlihat | Belum diuji | MouseEvent |
| 12 | Klik kartu | Kartu menjadi terpilih | Belum diuji | MouseEvent |
| 13 | Klik kembali kartu terpilih | Pilihan dibatalkan | Belum diuji | MouseEvent |
| 14 | Memilih tipe karakter pada filter | Data sesuai tipe ditampilkan | Belum diuji | ActionEvent |
| 15 | Menghapus karakter terpilih | Karakter terhapus dari daftar | Belum diuji | ActionEvent |
| 16 | Double-click kartu | Nama disalin ke form | Belum diuji | MouseEvent |
| 17 | Memilih filter tanpa hasil | Empty state ditampilkan | Belum diuji | ActionEvent |

## Ringkasan Regresi Sprint Sebelumnya (v0.7)

Fitur Sprint sebelumnya yang harus tetap berjalan:

- Penambahan karakter.
- Penampilan daftar karakter.
- Tampilan empty state.
- Penghitungan total karakter.
- Penghitungan rata-rata level.
- Validasi data karakter.
- Penghapusan karakter.

**Hasil pengujian regresi:** Isi jumlah PASS dan FAIL berdasarkan pengujian aplikasi yang sebenarnya.

## Arsitektur MVC

### Model

Model bertanggung jawab terhadap data karakter dan aturan bisnis.

File utama:
- Character.java
- CharacterManager.java
- CharacterType.java

### View

View bertanggung jawab terhadap tampilan antarmuka aplikasi menggunakan FXML.

File utama:
- CharacterView.fxml

### Controller

Controller bertanggung jawab menangani event, validasi input, menghubungkan View dengan Model, dan memperbarui tampilan.

File utama:
- CharacterController.java

## Analisis Google Docs

Dokumen analisis TP19 membahas enam topik:

1. JavaFX Event Model.
2. Perbandingan FXML, setOnXxx, dan addEventHandler.
3. Capturing, bubbling, dan consume().
4. Perbedaan EventHandler dan ChangeListener.
5. Tanggung jawab MVC pada fitur filter dan delete.
6. Urutan proses Save dan trade-off desain.

**Link Google Docs:**
[https://docs.google.com/document/d/1yhjGtY8bFQ1YGiUVZYxUGOTROYhYYbBaRlRDaA7umco/edit?usp=sharing].

## Informasi Git

Branch pengerjaan:

`feature/TP19-FlorentinaLubis`

Pull Request ditujukan ke branch:

`main`

## Kesimpulan

Pada Sprint #8 atau TP19, aplikasi Character Manager telah dikembangkan dengan konsep event handling untuk meningkatkan interaksi pengguna. Penerapan MVC membantu memisahkan tanggung jawab Model, View, dan Controller sehingga aplikasi lebih terstruktur dan mudah dikembangkan.