# CONTRACT — Character Manager v0.7

Dokumen ini merupakan kesepakatan teknis antaranggota kelompok dalam mengembangkan aplikasi Character Manager menggunakan arsitektur Model–View–Controller (MVC).

Tujuannya adalah memastikan bagian Model, View, dan Controller dapat terhubung dengan baik tanpa mengubah kesepakatan antarlapisan secara sepihak.

## 1. Model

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
| `Character(name, type, level)` | Membuat objek karakter baru |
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

Enum `CharacterType` menyediakan tipe karakter:

- `WARRIOR`
- `MAGE`
- `ARCHER`

### Class CharacterManager

Class `CharacterManager` bertanggung jawab mengelola koleksi karakter.

| Method | Fungsi |
|---|---|
| `addCharacter(Character)` | Menambahkan karakter dan menolak nama duplikat |
| `isNameTaken(String)` | Memeriksa apakah nama sudah digunakan |
| `findByName(String)` | Mencari karakter berdasarkan nama |
| `removeCharacter(String)` | Menghapus karakter berdasarkan nama |
| `getAllCharacters()` | Mengambil salinan daftar karakter |
| `getTotalCharacters()` | Menghitung jumlah karakter |
| `getAverageLevel()` | Menghitung rata-rata level karakter |

Aturan Model:

1. Nama karakter harus unik tanpa membedakan huruf besar dan kecil.
2. Maksimal 20 karakter.
3. Rata-rata level bernilai 0 jika daftar karakter kosong.
4. Daftar yang dikembalikan melalui `getAllCharacters()` merupakan salinan.
5. Model tidak boleh mengimpor `javafx.*` atau `javax.swing.*`.

## 2. View / FXML

**Penanggung jawab:** View Manager

**Lokasi file:**

```text
src/main/resources/com/charactermanager/view/CharacterView.fxml
```

**Controller yang digunakan FXML:**

```text
com.unpri.charactermanager.controller.CharacterController
```

### Kontrak fx:id

| fx:id | Tipe Node | Fungsi |
|---|---|---|
| `nameField` | TextField | Input nama karakter |
| `typeComboBox` | ComboBox | Memilih tipe karakter |
| `levelField` | TextField | Input level karakter |
| `characterContainer` | VBox | Wadah daftar karakter |
| `emptyStateContainer` | Container | Tampilan ketika daftar kosong |
| `emptyStateIcon` | Label | Ikon kondisi kosong |
| `emptyStateTitle` | Label | Judul kondisi kosong |
| `emptyStateDescription` | Label | Deskripsi kondisi kosong |
| `totalCharactersLabel` | Label | Jumlah seluruh karakter |
| `averageLevelLabel` | Label | Rata-rata level |
| `versionLabel` | Label | Informasi versi aplikasi |

### Kontrak Tombol

| Tombol | Handler | Fungsi |
|---|---|---|
| Save Character | `#handleSave` | Menyimpan karakter |
| Reset Form | `#handleReset` | Mengosongkan formulir |

Aturan View:

1. View bertugas menampilkan antarmuka aplikasi.
2. View tidak mengelola data karakter secara langsung.
3. Nama `fx:id` harus sesuai dengan field pada Controller.
4. Perubahan nama `fx:id` harus dikomunikasikan kepada Controller Manager.

## 3. Controller

**Penanggung jawab:** Controller Manager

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
- Memanggil `CharacterManager` untuk menyimpan karakter.
- Menangani pesan kesalahan dan keberhasilan.
- Menampilkan daftar karakter.
- Memperbarui jumlah dan rata-rata level.
- Menangani penghapusan karakter.
- Mengosongkan formulir.

### Kontrak Method

| Method | Keterangan |
|---|---|
| `initialize()` | Menginisialisasi komponen FXML dan tipe karakter |
| `handleSave()` | Memproses input dan menyimpan karakter |
| `handleReset()` | Mengosongkan formulir |
| `refreshCharacterList()` | Memperbarui daftar karakter |
| `updateStatistics()` | Memperbarui jumlah dan rata-rata level |

## 4. Kontrak Integrasi MVC

Alur penambahan karakter:

```text
View
  ↓
Pengguna memasukkan data
  ↓
Controller.handleSave()
  ↓
Controller memvalidasi input
  ↓
Character dibuat
  ↓
CharacterManager.addCharacter()
  ↓
Controller.refreshCharacterList()
  ↓
Controller.updateStatistics()
  ↓
View diperbarui
```

Alur penghapusan karakter:

```text
Pengguna menekan DELETE
  ↓
Controller menerima aksi
  ↓
CharacterManager.removeCharacter()
  ↓
Controller.refreshCharacterList()
  ↓
Controller.updateStatistics()
  ↓
View diperbarui
```

## 5. Kontrak Aplikasi Utama

Class utama aplikasi:

```text
com.unpri.charactermanager.CharacterManagerApp
```

Tugas aplikasi utama:

1. Menjalankan JavaFX Application.
2. Memuat file FXML.
3. Menginisialisasi Controller.
4. Membuat Scene.
5. Menampilkan Stage aplikasi.

Resource FXML harus dimuat sesuai lokasi sebenarnya:

```text
/com/charactermanager/view/CharacterView.fxml
```

## 6. Aturan Perubahan Kontrak

1. Perubahan nama method Model harus dikomunikasikan kepada Controller Manager.
2. Perubahan nama `fx:id` harus dikomunikasikan kepada Controller Manager.
3. Perubahan handler tombol harus disepakati bersama.
4. Perubahan aturan validasi harus disepakati oleh anggota kelompok.
5. Perubahan kontrak harus dijelaskan dalam Pull Request.
6. Pull Request yang mengubah kontrak diberi label `contract`.
7. Perubahan kontrak harus diperiksa oleh ketiga anggota kelompok sebelum digabungkan.

## 7. Aturan Kolaborasi Git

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
7. Konflik Git harus diselesaikan dan diperiksa sebelum merge.

Contoh pesan commit:

```bash
feat(model): add character validation
feat(view): create character form
feat(controller): handle character submission
fix(controller): improve input validation
docs: update project documentation
```

## 8. Kriteria Penerimaan

Proyek dinyatakan berhasil apabila:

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

## 9. Persetujuan Anggota Kelompok

Dengan adanya dokumen CONTRACT ini, seluruh anggota kelompok menyetujui pembagian tugas, aturan integrasi, dan tanggung jawab masing-masing bagian dalam pengembangan Character Manager v0.7.

| Nama | Peran | Persetujuan |
|---|---|---|
| Florentina Lubis | Controller Manager | [Setuju / 27 November 2026] |
| Keysi Permata Sari | View Manager | [Setuju / 27 November 2026] |
| Putri Celandy Br Bangun | Model Manager | [Setuju / 27 November 2026] |