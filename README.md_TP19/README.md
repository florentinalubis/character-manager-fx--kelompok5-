
# Character Manager - Sprint #8 (TP19)

## 1. Deskripsi

Character Manager adalah aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola data karakter. Pada Sprint #8, aplikasi dikembangkan dengan menerapkan Event Handling, filter karakter, pemilihan kartu, dan penghapusan karakter.

Pengembangan ini menggunakan konsep MVC (Model, View, Controller) agar setiap bagian aplikasi memiliki tanggung jawab masing-masing.

## 2. Tujuan

- Memahami penerapan Event Handling pada JavaFX.
- Menggunakan ActionEvent, MouseEvent, dan KeyEvent.
- Menerapkan ChangeListener untuk memantau perubahan teks.
- Membuat fitur filter karakter berdasarkan tipe.
- Menerapkan pemilihan dan penghapusan kartu karakter.
- Memahami pembagian tanggung jawab Model, View, dan Controller.

## 3. Fitur Sprint #8

### A. Name Counter
Menampilkan jumlah karakter nama dengan format n/20.

### B. Save Button
Tombol Save dinonaktifkan ketika nama karakter masih kosong.

### C. Error Message
Pesan error akan dihapus ketika pengguna mulai mengetik kembali.

### D. Escape Key
Tombol Escape digunakan untuk mengosongkan form.

### E. Card Hover
Kartu karakter berubah tampilan ketika pointer diarahkan ke kartu.

### F. Card Selection
Kartu karakter dapat dipilih dengan klik mouse.

### G. Double Click
Klik dua kali pada kartu akan memasukkan nama karakter ke dalam form.

### H. Filter Character
Karakter dapat difilter berdasarkan tipe WARRIOR, MAGE, dan ARCHER.

### I. Delete Selected
Karakter yang dipilih dapat dihapus melalui tombol Delete.

### J. Header Count
Menampilkan jumlah karakter yang sedang ditampilkan dibandingkan jumlah keseluruhan karakter.

## 4. Struktur MVC

| Bagian | Tanggung Jawab |
|---|---|
| Model | Mengelola data karakter dan aturan bisnis. |
| View | Menampilkan antarmuka aplikasi menggunakan FXML. |
| Controller | Menghubungkan View dengan Model dan menangani event pengguna. |

## 5. Peta Event Handler

| Komponen | Event | Handler |
|---|---|---|
| Save Button | ActionEvent | handleSave() |
| Reset Button | ActionEvent | handleReset() |
| Name Field | KeyEvent | handleNameKey() |
| Name Field | ChangeListener | Memperbarui counter nama |
| Filter ComboBox | ActionEvent | handleFilter() |
| Delete Button | ActionEvent | handleDelete() |
| Character Card | Mouse Entered | setOnMouseEntered() |
| Character Card | Mouse Exited | setOnMouseExited() |
| Character Card | Mouse Clicked | setOnMouseClicked() |

## 6. Pengujian

| No. | Pengujian | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Nama kosong | Counter menunjukkan 0/20 | Diisi setelah pengujian |
| 2 | Mengetik nama | Counter bertambah | Diisi setelah pengujian |
| 3 | Nama mencapai 20 karakter | Counter menunjukkan 20/20 | Diisi setelah pengujian |
| 4 | Menghapus nama | Tombol Save nonaktif | Diisi setelah pengujian |
| 5 | Mengetik setelah error | Pesan error hilang | Diisi setelah pengujian |
| 6 | Menekan Escape | Form dikosongkan | Diisi setelah pengujian |
| 7 | Menekan Save tanpa nama | Validasi ditampilkan | Diisi setelah pengujian |
| 8 | Menyimpan karakter valid | Karakter berhasil ditambahkan | Diisi setelah pengujian |
| 9 | Hover pada kartu | Tampilan kartu berubah | Diisi setelah pengujian |
| 10 | Pointer keluar kartu | Tampilan normal kembali | Diisi setelah pengujian |
| 11 | Klik kartu | Kartu menjadi terpilih | Diisi setelah pengujian |
| 12 | Double-click kartu | Nama masuk ke form | Diisi setelah pengujian |
| 13 | Memilih filter WARRIOR | Hanya WARRIOR tampil | Diisi setelah pengujian |
| 14 | Memilih filter MAGE | Hanya MAGE tampil | Diisi setelah pengujian |
| 15 | Delete Selected | Karakter terpilih dihapus | Diisi setelah pengujian |

## 7. Regression Test Sprint #7

Pengujian ulang fitur sebelumnya meliputi:

- Menambahkan karakter dengan data valid.
- Validasi nama karakter.
- Validasi tipe karakter.
- Validasi level karakter.
- Mencegah nama karakter duplikat.
- Menampilkan daftar karakter.
- Menampilkan statistik karakter.
- Mengosongkan form menggunakan Reset.

## 8. Screenshot Aplikasi

Tambahkan screenshot asli aplikasi pada bagian berikut:

1. Screenshot Name Counter.(![alt text](image.png))
2. Screenshot Card Hover.(![alt text](image-1.png))
3. Screenshot Card Selected.(![alt text](image-2.png))
4. Screenshot Filter Aktif.(![alt text](image-3.png))

## 9. Custom Behavior

Custom behavior yang diterapkan adalah Double Click pada Character Card.

Ketika pengguna mengklik kartu karakter sebanyak dua kali, nama karakter akan otomatis dimasukkan ke dalam kolom nama. Setelah itu, fokus berpindah ke kolom nama sehingga pengguna dapat melanjutkan pengeditan.

Event ini ditangani menggunakan MouseEvent melalui method setOnMouseClicked().

## 10. Kesimpulan

Pada Sprint #8, aplikasi Character Manager dikembangkan dengan penambahan berbagai Event Handling pada JavaFX.

Fitur tersebut membuat interaksi pengguna menjadi lebih mudah. Penerapan MVC juga membantu memisahkan tanggung jawab antara tampilan, pengelolaan event, dan pengelolaan data karakter.

## 11. Cara Menjalankan Aplikasi

Jalankan perintah berikut melalui terminal VS Code dari folder utama proyek:

```bash
mvn clean compile
mvn javafx:run
```

## 12. Conventional Commits

Contoh commit yang dapat digunakan sesuai perubahan yang dilakukan:

- feat(view): add sprint 8 controls
- feat(controller): add name counter listener
- feat(controller): handle escape key
- feat(controller): add card hover and selection
- feat(controller): add character filter
- feat(controller): add double click and delete

## docs: update TP19 README
[https://docs.google.com/document/d/1rr7bZGjN-gG70qO8AjzRRETElOeSz_qD6a7-blvTRb4/edit?usp=sharing]