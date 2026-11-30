# CONTRACT — Character Manager FX v0.7

Dokumen ini merupakan kesepakatan teknis antaranggota Kelompok 5 dalam mengembangkan aplikasi Character Manager menggunakan arsitektur Model–View–Controller (MVC).

Tujuannya adalah memastikan bagian Model, View, dan Controller dapat terhubung dengan baik dan setiap anggota memahami tanggung jawab masing-masing.

## 1. Informasi Anggota Kelompok

| Nama | NIM | Peran |
|---|---|---|
| Florentina Lubis | 253303621213 | Controller Manager |
| Keysi Permata Sari | 253303621228 | View Manager |
| Putri Celandy Br Bangun | 253303621231 | Model Manager |

## 2. Kontrak Model

**Penanggung jawab:** Model Manager

**Package:**

```text
com.unpri.charactermanager.model
```

File yang digunakan:
- `Character.java`
- `CharacterManager.java`
- `CharacterType.java`

### Class Character

Class `Character` digunakan untuk menyimpan informasi karakter.

| Method | Fungsi |
|---|---|
| `Character(name, type, level)` | Membuat objek karakter |
| `getName()` | Mengambil nama karakter |
| `getType()` | Mengambil tipe karakter |
| `getLevel()` | Mengambil level karakter |
| `equals()` | Membandingkan karakter berdasarkan nama |
| `hashCode()` | Menghasilkan hash berdasarkan nama |

Aturan validasi:
- Nama tidak boleh kosong.
- Nama maksimal 20 karakter.
- Tipe karakter tidak boleh null.
- Level harus berada pada rentang 1–99.
- Level MAGE maksimal 60.

### Class CharacterType

Enum `CharacterType` menyediakan tiga tipe karakter:

- `WARRIOR`
- `MAGE`
- `ARCHER`

### Class CharacterManager

Class ini bertanggung jawab mengelola koleksi karakter.

| Method | Fungsi |
|---|---|
| `addCharacter(Character)` | Menambahkan karakter; melempar IllegalArgumentException jika tidak valid |
| `isNameTaken(String)` | Memeriksa apakah nama sudah digunakan |
| `findByName(String)` | Mencari karakter berdasarkan nama |
| `removeCharacter(String)` | Menghapus karakter berdasarkan nama dan mengembalikan boolean |
| `getAllCharacters()` | Mengambil salinan daftar karakter |
| `getTotalCharacters()` | Menghitung jumlah karakter |
| `getAverageLevel()` | Menghitung rata-rata level karakter |

Aturan Model:
1. Nama karakter harus unik tanpa membedakan huruf besar dan kecil.
2. Jumlah karakter maksimal 20.
3. Rata-rata level bernilai 0 jika daftar karakter kosong.
4. `getAllCharacters()` harus mengembalikan salinan daftar.
5. Model tidak boleh bergantung pada komponen JavaFX atau Swing.

## 3. Kontrak View / FXML

**Penanggung jawab:** View Manager

**Lokasi file:**

```text
src/main/resources/com/charactermanager/view/CharacterView.fxml
```

**Controller yang digunakan:**

```text
com.unpri.charactermanager.controller.CharacterController
```

### Kontrak fx:id

| fx:id | Tipe | Fungsi |
|---|---|---|
| `nameField` | TextField | Input nama karakter |
| `typeComboBox` | ComboBox<CharacterType> | Memilih tipe karakter |
| `levelField` | TextField | Input level karakter |
| `characterContainer` | VBox | Wadah daftar karakter |
| `emptyStateContainer` | VBox | Tampilan ketika daftar kosong |
| `emptyStateIcon` | Label | Ikon kondisi kosong |
| `emptyStateTitle` | Label | Judul kondisi kosong |
| `emptyStateDescription` | Label | Deskripsi kondisi kosong |
| `totalCharactersLabel` | Label | Menampilkan jumlah karakter |
| `averageLevelLabel` | Label | Menampilkan rata-rata level |
| `versionLabel` | Label | Informasi versi aplikasi |

### Kontrak Tombol

| Tombol | Handler | Fungsi |
|---|---|---|
| SAVE CHARACTER | `#handleSave` | Menyimpan karakter |
| RESET FORM | `#handleReset` | Mengosongkan formulir |

Aturan View:
1. View bertugas menampilkan antarmuka aplikasi.
2. View tidak mengelola aturan bisnis secara langsung.
3. Nama `fx:id` harus sesuai dengan field pada Controller.
4. Perubahan nama komponen harus dikomunikasikan kepada Controller Manager.
5. Tombol DELETE dibuat secara dinamis oleh Controller pada setiap kartu karakter.

## 4. Kontrak Controller

**Penanggung jawab:** Florentina Lubis – Controller Manager

**Package:**

```text
com.unpri.charactermanager.controller
```

**Class:**

```text
CharacterController.java
```

### Tanggung Jawab Controller

- Menghubungkan View dengan Model.
- Mengambil input dari formulir.
- Memeriksa kelengkapan input.
- Membuat objek Character.
- Memanggil CharacterManager untuk mengelola data.
- Menangani pesan kesalahan dan keberhasilan.
- Menampilkan daftar karakter.
- Memperbarui jumlah dan rata-rata level.
- Menangani penghapusan karakter.
- Mengosongkan formulir.

### Kontrak Method

| Method | Akses | Fungsi |
|---|---|---|
| `initialize()` | Public | Menginisialisasi komponen FXML dan tipe karakter |
| `handleSave()` | Private | Memproses input dan menyimpan karakter |
| `handleReset()` | Private | Mengosongkan formulir |
| `refreshCharacterList()` | Private | Memperbarui daftar karakter |
| `updateStatistics()` | Private | Memperbarui jumlah dan rata-rata level |
| `clearForm()` | Private | Mengosongkan seluruh input |
| `createCharacterCard(Character)` | Private | Membuat tampilan kartu karakter |
| `showAlert(...)` | Private | Menampilkan pesan kepada pengguna |

Controller memiliki objek `CharacterManager` yang dibuat secara langsung di dalam class.

## 5. Kontrak Integrasi MVC

### Alur Penambahan Karakter

```text
Pengguna memasukkan data
        |
        v
View (CharacterView.fxml)
        |
        v
Controller.handleSave()
        |
        v
Controller memeriksa input
        |
        v
Membuat objek Character
        |
        v
CharacterManager.addCharacter()
        |
        v
Controller.refreshCharacterList()
        |
        v
Controller.updateStatistics()
        |
        v
View diperbarui
```

Jika input tidak valid atau nama sudah digunakan, Model atau Controller memberikan pesan kesalahan dan karakter tidak ditambahkan.

### Alur Penghapusan Karakter

```text
Pengguna menekan DELETE
        |
        v
Controller menerima aksi
        |
        v
CharacterManager.removeCharacter()
        |
        v
Controller.refreshCharacterList()
        |
        v
Controller.updateStatistics()
        |
        v
View diperbarui
```

## 6. Kontrak Aplikasi Utama

Class utama:

```text
com.unpri.charactermanager.CharacterManagerApp
```

Tanggung jawab:
1. Menjalankan JavaFX Application.
2. Memuat file FXML.
3. Membuat Scene.
4. Menampilkan Stage aplikasi.

Resource FXML dipanggil melalui lokasi:

```text
/com/charactermanager/view/CharacterView.fxml
```

## 7. Aturan Perubahan Kontrak

1. Perubahan nama method Model harus dikomunikasikan kepada Controller Manager.
2. Perubahan nama `fx:id` harus dikomunikasikan kepada Controller Manager.
3. Perubahan handler tombol harus disepakati bersama.
4. Perubahan aturan validasi harus disepakati oleh anggota kelompok.
5. Perubahan kontrak harus dijelaskan dalam Pull Request.
6. Pull Request yang mengubah kontrak diberi label `contract`.
7. Perubahan kontrak harus diperiksa dan disetujui oleh anggota kelompok sebelum merge.

## 8. Aturan Kolaborasi Git

Branch yang digunakan:

| Branch | Tanggung Jawab |
|---|---|
| `main` | Versi utama aplikasi |
| `feature/model` | Pengembangan Model |
| `feature/view` | Pengembangan View |
| `feature/controller` | Pengembangan Controller |

Aturan kolaborasi:
1. Setiap anggota mengerjakan bagian sesuai tanggung jawab.
2. Setiap perubahan disimpan menggunakan commit.
3. Pesan commit menggunakan Conventional Commits.
4. Perubahan dikirim melalui Pull Request.
5. Anggota lain melakukan pemeriksaan sebelum merge.
6. Tidak menghapus atau menimpa pekerjaan anggota lain.
7. Konflik Git harus diselesaikan sebelum merge.

Contoh pesan commit:

```bash
feat(model): add character validation
feat(view): create character form
feat(controller): handle character submission
fix(controller): improve input validation
docs: update project documentation
```

## 9. Kriteria Penerimaan

Kriteria berikut harus diuji sebelum proyek dinyatakan selesai:

- [ ] Maven berhasil melakukan compile.
- [ ] Aplikasi JavaFX berhasil dijalankan.
- [ ] Form tambah karakter dapat digunakan.
- [ ] Nama kosong ditolak.
- [ ] Nama duplikat ditolak.
- [ ] Tipe karakter dapat dipilih.
- [ ] Level tidak valid ditolak.
- [ ] Karakter berhasil ditambahkan.
- [ ] Karakter berhasil dihapus.
- [ ] Form dapat di-reset.
- [ ] Total karakter diperbarui.
- [ ] Rata-rata level diperbarui.
- [ ] Tampilan kondisi kosong berfungsi.
- [ ] Integrasi Model, View, dan Controller berjalan dengan baik.

## 10. Persetujuan Anggota Kelompok

Setiap anggota membaca dan menyetujui kontrak teknis ini sebelum dokumen dinyatakan final.

| Nama | Peran | Status Persetujuan |
|---|---|---|
| Florentina Lubis | Controller Manager | Menunggu konfirmasi |
| Keysi Permata Sari | View Manager | Menunggu konfirmasi |
| Putri Celandy Br Bangun | Model Manager | Menunggu konfirmasi |

Versi dokumen: v0.7  
Repository: https://github.com/florentinalubis/character-manager-fx--kelompok5-