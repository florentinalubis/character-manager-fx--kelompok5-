# TP19 CHARACTER MANAGER – SPRINT #8

## Event Handling: Mouse, Key, Listener & Analisis MVC

**Tugas:** TP19 – AP26 Belajar Praktik  
**Mata Kuliah:** Java Visual (SIH-6406)   
**Nama:** Keysi Permata Sari  
**NIM:** 253303621228  
**Versi:** 0.8  
**Tanggal:** 22 Desember 2026

---

# 1. DESKRIPSI PROYEK

Character Manager merupakan aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola koleksi karakter RPG. Aplikasi ini dikembangkan menggunakan konsep Model-View-Controller (MVC).

Pada Sprint #8, aplikasi dikembangkan dengan menambahkan mekanisme event handling menggunakan MouseEvent, KeyEvent, ActionEvent, dan ChangeListener.

Pengembangan ini merupakan kelanjutan dari Character Manager Sprint #7 (versi 0.7).

# 2. TUJUAN PENGEMBANGAN

1. Memahami penerapan event handling pada JavaFX.
2. Mengimplementasikan event mouse pada kartu karakter.
3. Mengimplementasikan event keyboard.
4. Menggunakan ChangeListener untuk memantau perubahan input.
5. Mengimplementasikan fitur filter karakter.
6. Menambahkan fitur pemilihan dan penghapusan karakter.
7. Mempertahankan prinsip arsitektur MVC.

# 3. TEKNOLOGI YANG DIGUNAKAN

| Teknologi | Keterangan |
|---|---|
| Java | Bahasa pemrograman |
| JavaFX | Framework antarmuka desktop |
| FXML | Mendefinisikan tampilan aplikasi |
| CSS | Mengatur tampilan aplikasi |
| Maven | Manajemen proyek |
| Git & GitHub | Version control |
| MVC | Arsitektur aplikasi |

# 4. FITUR SPRINT #8

## 4.1 Live Character Name Counter

- Menampilkan jumlah karakter dengan format `n/20`.
- Maksimal nama 20 karakter.
- Tombol Save nonaktif ketika nama kosong.
- Pesan error dibersihkan ketika pengguna mengetik kembali.

## 4.2 Mouse Hover Effect

Ketika kursor diarahkan ke kartu karakter, tampilan kartu berubah. Ketika kursor meninggalkan kartu, tampilan kembali normal.

Efek hover tidak boleh menimpa tampilan kartu yang sedang dipilih.

## 4.3 Character Selection

Pengguna dapat memilih kartu karakter dengan klik mouse. Kartu terpilih mendapatkan tampilan khusus dan tombol Delete aktif.

## 4.4 Keyboard Event

Tombol Escape digunakan untuk membersihkan form melalui method `resetForm()`.

## 4.5 Double Click Character

Double-click pada kartu karakter akan menyalin nama karakter ke kolom nama dan memberikan fokus ke kolom tersebut.

## 4.6 Character Filter

Pengguna dapat memfilter karakter berdasarkan tipe menggunakan method `findByType()` pada Model.

Header koleksi menampilkan jumlah karakter dengan format `n dari total karakter`.

## 4.7 Delete Selected Character

Pengguna dapat menghapus karakter yang dipilih menggunakan tombol Delete. Controller memanggil method `removeCharacter(String)` pada Model.

# 5. IMPLEMENTASI EVENT HANDLING

| Event | Komponen | Fungsi |
|---|---|---|
| ActionEvent | Save Button | Menyimpan karakter |
| ActionEvent | Reset Button | Membersihkan form |
| ActionEvent | Filter ComboBox | Memfilter karakter |
| ActionEvent | Delete Button | Menghapus karakter |
| KeyEvent | Name Field | Menangani Escape |
| MouseEvent | Character Card | Memilih karakter |
| MouseEvent | Character Card | Efek hover |
| MouseEvent | Character Card | Double-click |
| ChangeListener | Name Field | Memantau perubahan nama |

## 5.1 ChangeListener

ChangeListener dipasang pada `textProperty()` dari nameField untuk memperbarui counter, menonaktifkan tombol Save ketika nama kosong, dan membersihkan pesan error ketika pengguna mengetik.

## 5.2 Mouse Event

Mouse event digunakan untuk menangani hover, pemilihan kartu, dan double-click.

## 5.3 Keyboard Event

Key event digunakan untuk menangani tombol Escape dan menjalankan `resetForm()`.

# 6. PENERAPAN MVC

Aplikasi menggunakan arsitektur Model-View-Controller.

| Bagian | Tanggung Jawab |
|---|---|
| Model | Mengelola data karakter |
| View | Menampilkan antarmuka menggunakan FXML |
| Controller | Menangani event dan menghubungkan View dengan Model |

## 6.1 Model

Mengelola data karakter, menambahkan, mencari, memfilter, dan menghapus karakter.

## 6.2 View

Menampilkan form input, tombol, daftar karakter, filter, dan statistik.

## 6.3 Controller

Menangani interaksi pengguna, validasi input, dan memanggil operasi Model.

# 7. SCREENSHOT IMPLEMENTASI

## 7.1 Live Character Counter

Menampilkan counter nama dengan format `n/20`.

![Live Character Counter](![alt text](image.png))

## 7.2 Mouse Hover

Menampilkan efek hover pada kartu karakter.

![Mouse Hover](![alt text](image-1.png))

## 7.3 Selected Character

Menampilkan kartu karakter yang dipilih dan statusnya.

![Selected Character](![alt text](image-2.png))

## 7.4 Character Filter

Menampilkan hasil filter dan jumlah karakter `n dari total`.

![Character Filter](![alt text](image-3.png))

# 8. TABEL PENGUJIAN TP19

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual | Konsep Event |
|---|---|---|---|---|
| 1 | Membuka aplikasi | Aplikasi tampil normal | Belum diuji | JavaFX Application |
| 2 | Mengisi nama | Counter bertambah | Belum diuji | ChangeListener |
| 3 | Mengosongkan nama | Save nonaktif | Belum diuji | ChangeListener |
| 4 | Nama lebih dari 20 karakter | Input dibatasi | Belum diuji | TextFormatter |
| 5 | Mengetik setelah error | Error dibersihkan | Belum diuji | ChangeListener |
| 6 | Menekan Escape | Form dibersihkan | Belum diuji | KeyEvent |
| 7 | Menekan Save | Karakter disimpan | Belum diuji | ActionEvent |
| 8 | Menekan Reset | Form dibersihkan | Belum diuji | ActionEvent |
| 9 | Mouse masuk kartu | Hover muncul | Belum diuji | MouseEvent |
| 10 | Mouse keluar kartu | Tampilan normal | Belum diuji | MouseEvent |
| 11 | Klik kartu | Kartu terpilih | Belum diuji | MouseEvent |
| 12 | Double-click kartu | Nama masuk ke form | Belum diuji | MouseEvent |
| 13 | Memilih filter | Daftar terfilter | Belum diuji | ActionEvent |
| 14 | Memilih karakter | Delete aktif | Belum diuji | MouseEvent |
| 15 | Menghapus karakter | Data dihapus dari Model | Belum diuji | ActionEvent |
| 16 | Filter tanpa hasil | Empty state muncul | Belum diuji | ActionEvent |
| 17 | Delete tanpa pilihan | Penghapusan tidak dilakukan | Belum diuji | Validasi Controller |

# 9. REGRESSION TESTING SPRINT #7

| No. | Fitur | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Menambahkan karakter | Data tersimpan | Belum diuji |
| 2 | Validasi nama | Nama kosong ditolak | Belum diuji |
| 3 | Validasi tipe | Tipe wajib dipilih | Belum diuji |
| 4 | Validasi level | Level 1–99 | Belum diuji |
| 5 | Daftar karakter | Karakter tampil | Belum diuji |
| 6 | Statistik | Total dan rata-rata diperbarui | Belum diuji |

# 10. HANDLER MAPPING

| Komponen | Event | Handler |
|---|---|---|
| saveButton | ActionEvent | handleSave() |
| resetButton | ActionEvent | handleReset() |
| filterCombo | ActionEvent | handleFilter() |
| nameField | KeyEvent | handleNameKey() |
| nameField | ChangeListener | textProperty listener |
| Character Card | MouseEvent | handleCardClick() |
| Delete Button | ActionEvent | handleDelete() |
| Character Card | Mouse Entered | Hover handler |
| Character Card | Mouse Exited | Hover handler |

# 11. ANALISIS EVENT PROPAGATION

JavaFX memiliki mekanisme event dispatch yang terdiri dari:

- **Capturing Phase:** Event bergerak dari root menuju target melalui event filter.
- **Bubbling Phase:** Event bergerak dari target kembali menuju root melalui event handler.
- **Event Consume:** Method `consume()` menghentikan penyebaran event lebih lanjut.

# 12. CONVENTIONAL COMMITS

Contoh commit yang digunakan dalam pengembangan Sprint #8:

```bash
git add .
git commit -m "feat(tp19): add character name counter"

git add .
git commit -m "feat(tp19): implement escape key handling"

git add .
git commit -m "feat(tp19): add character card hover effects"

git add .
git commit -m "feat(tp19): implement character selection"

git add .
git commit -m "feat(tp19): add double click character editing"

git add .
git commit -m "feat(tp19): implement character filter"

git add .
git commit -m "feat(tp19): add selected character deletion"

git add .
git commit -m "docs(tp19): add README and test documentation"

# 13. LINK GOOGLE DOCS

Dokumen analisis konseptual TP19 – Character Manager Sprint #8 berisi pembahasan mengenai:

1. Event Source, Event Object, Event Handler, dan Event Registration.
2. Perbandingan FXML, setOnXxx(), dan addEventHandler().
3. Capturing Phase, Bubbling Phase, dan Event Consume.
4. Perbedaan EventHandler dan ChangeListener.
5. Pembagian tanggung jawab MVC pada fitur Filter dan Delete.
6. Sequence Diagram proses Save Character dan analisis trade-off implementasi.

**Link Google Docs:**

[Klik di sini untuk membuka dokumen analisis TP19](https://docs.google.com/document/d/1rBwESykb0dYIQEOursE6BfoKvkrbFmR34n0GcfG44nI/edit?usp=sharing)

# 14. KESIMPULAN

Pada Sprint #8, Character Manager dikembangkan dengan menerapkan berbagai mekanisme event handling pada JavaFX.

Pengembangan mencakup penggunaan MouseEvent, KeyEvent, ActionEvent, dan ChangeListener untuk meningkatkan interaksi pengguna dengan aplikasi.

Fitur filter, pemilihan karakter, double-click, dan penghapusan karakter dikembangkan dengan tetap mempertahankan pemisahan tanggung jawab Model, View, dan Controller.

