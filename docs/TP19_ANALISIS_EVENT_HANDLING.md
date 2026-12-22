# Analisis Event Handling JavaFX — TP19

**Nama:** Florentina Lubis  
**NIM:** 253303621213  
**Mata Kuliah:** Java Visual SIH-6406  
**Topik:** Character Manager Sprint #8 — Event Handling dan MVC

## 1. Model event JavaFX: source, event, handler, dan registration

JavaFX menggunakan model event untuk menghubungkan tindakan pengguna dengan respons aplikasi. Source adalah komponen yang menghasilkan event, misalnya TextField, Button, ComboBox, atau kartu karakter berbentuk HBox. Event adalah objek yang membawa informasi tentang tindakan yang terjadi. Handler adalah kode yang menentukan respons aplikasi. Registration adalah proses memasangkan handler dengan source melalui API atau deklarasi FXML.

Pada aplikasi Character Manager, contoh pertama adalah ActionEvent dari tombol Save Character. Source-nya adalah saveButton, event-nya ActionEvent, dan handler-nya handleSave(). Handler membaca isi nameField, typeComboBox, serta levelField, memvalidasi data, kemudian meminta Model menyimpan karakter. Contoh kedua adalah MouseEvent dari kartu karakter. Source-nya HBox kartu, event-nya MouseEvent, dan handler-nya handleCardClick(). Handler membaca getClickCount() untuk membedakan klik tunggal dan klik ganda. Pada klik tunggal, kartu dipilih atau dibatalkan pilihannya. Pada klik ganda, nama karakter disalin ke nameField. Contoh ketiga adalah KeyEvent dari nameField. Handler handleNameKey() membaca event.getCode(); ketika nilainya KeyCode.ESCAPE, form direset dan event dihentikan dengan consume() agar tidak diteruskan ke handler lain yang tidak diperlukan.

## 2. Perbandingan FXML, setOnXxx, dan addEventHandler

FXML adalah cara deklaratif untuk mendefinisikan komponen dan menghubungkan event handler dengan metode Controller. Contohnya, tombol Save menggunakan onAction="#handleSave" dan nameField menggunakan onKeyPressed="#handleNameKey". Cara ini mudah dibaca karena hubungan komponen dan handler terlihat di file View.

setOnXxx adalah cara memasang satu handler utama pada properti event tertentu melalui kode Java, misalnya levelField.setOnAction(event -> handleSave()) atau card.setOnMouseClicked(...). Cara ini praktis untuk komponen dinamis yang dibuat oleh Controller, seperti kartu karakter.

addEventHandler memasang handler melalui sistem event handler JavaFX dan dapat digunakan untuk menambahkan handler tanpa mengganti handler utama yang telah dipasang. Dalam eksperimen AP26, setOnAction dapat menggantikan handler yang sebelumnya terpasang pada event yang sama sehingga handler Save yang lama tidak lagi dijalankan. addEventHandler dapat menambahkan handler lain pada event tersebut tanpa mengganti handler yang sudah terdaftar. Karena itu, pemilihan API harus memperhatikan apakah handler perlu diganti atau ditambahkan.

## 3. Event capturing, bubbling, dan consume()

Event JavaFX melewati jalur dari root menuju source pada fase capturing, lalu kembali melalui parent pada fase bubbling. Pada aplikasi ini, kartu karakter adalah HBox dan tombol Delete berada di dalamnya. Ketika pengguna menekan tombol Delete, event mouse dapat merambat dari tombol ke parent kartu. Jika event tersebut diperlakukan sebagai klik kartu biasa, kartu yang sedang dipilih bisa menjadi tidak dipilih sebelum aksi Delete dijalankan.

Untuk mencegah konflik tersebut, tombol Delete menggunakan handler mouse yang memanggil consume(). Tindakan ini menghentikan propagasi event mouse dari tombol ke kartu. consume() tepat digunakan ketika suatu kontrol anak memiliki aksi tersendiri yang tidak boleh dianggap sebagai aksi parent. Namun, consume() tidak boleh digunakan sembarangan karena dapat mencegah parent atau komponen lain menerima event yang mungkin mereka perlukan.

## 4. EventHandler dibandingkan ChangeListener

EventHandler merespons event diskret seperti klik tombol, klik mouse, atau penekanan tombol keyboard. ChangeListener mengamati perubahan nilai suatu property. Counter nama menggunakan ChangeListener pada nameField.textProperty() karena setiap perubahan teks harus langsung memperbarui tampilan jumlah karakter dan status tombol Save. Listener juga berjalan ketika program memanggil nameField.clear(), karena clear() mengubah nilai property teks. Dengan demikian, counter kembali ke 0/20 dan Save menjadi nonaktif.

Tombol Save yang nonaktif saat nama kosong membantu pengalaman pengguna, tetapi tidak menggantikan validateName atau validasi pada Model. Validasi tetap diperlukan karena data dapat berasal dari jalur lain, nilai dapat berubah di antara pemeriksaan dan penyimpanan, atau aturan bisnis harus tetap berlaku walaupun UI tidak digunakan. Pengujian nomor 10 pada matriks menguji kondisi nama kosong dan memastikan penyimpanan tidak dilakukan.

## 5. Tanggung jawab MVC untuk filter dan Delete

Dalam pola MVC, View bertanggung jawab menampilkan filter, kartu, tombol, serta status pilihan. Controller menerima event dari ComboBox dan kartu, membaca nilai filter, kemudian meminta Model menyediakan data yang sesuai. Model menjalankan pencarian melalui findByType(). Dengan demikian, Controller tidak mengulang logika penyaringan data dan tidak mengakses list internal Model secara langsung.

Untuk penghapusan, Controller memastikan sebuah kartu dipilih lalu memanggil removeCharacter(String) pada Model. Model yang bertanggung jawab mengubah koleksi karakter. Setelah operasi berhasil, Controller memperbarui tampilan dan statistik. Pembagian ini membuat aturan data berada di Model, interaksi berada di Controller, dan penyajian berada di View.

## 6. Urutan proses Save dan kompromi implementasi

Urutan proses Save adalah: pengguna mengisi nameField, memilih tipe dan memasukkan level; ChangeListener memperbarui counter dan status tombol; pengguna menekan Save; ActionEvent diterima handleSave(); Controller membaca input dan melakukan pemeriksaan awal; Controller membuat objek Character; CharacterManager memeriksa aturan bisnis seperti nama duplikat dan batas jumlah; jika valid, Model menambahkan karakter; Controller memanggil resetForm(), refreshCharacterList(), dan updateStatistics(); kartu baru kemudian ditampilkan oleh View.

Pada Sprint #8, kartu dinamis masih menggunakan setStyle() untuk memberikan warna normal, hover, dan selected. Ini merupakan kompromi agar perubahan visual dapat diterapkan cepat tanpa menambah stylesheet khusus untuk setiap state. Pada tahap TP22, style tersebut sebaiknya dipindahkan ke CSS dengan style class seperti card-normal, card-hover, dan card-selected agar desain lebih mudah dirawat. Controller juga masih membuat instance CharacterManager secara langsung. Untuk tahap aplikasi yang lebih besar, dependency dapat dipisahkan melalui constructor atau factory agar pengujian lebih mudah. Ketika database ditambahkan, Model atau repository akan menjadi lapisan yang menangani penyimpanan permanen, sedangkan Controller tetap berkomunikasi melalui operasi Model dan tidak menjalankan SQL secara langsung.

## Kesimpulan

Event handling membuat Character Manager lebih responsif terhadap tindakan pengguna. ChangeListener sesuai untuk perubahan teks yang berlangsung terus-menerus, sedangkan EventHandler sesuai untuk tindakan diskret seperti klik, pemilihan kartu, dan tombol Escape. Pemisahan tanggung jawab MVC memastikan penyaringan dan penghapusan data dilakukan oleh Model, sementara Controller mengatur alur interaksi. Implementasi ini menjadi dasar untuk pengembangan lanjutan melalui CSS dan database.
