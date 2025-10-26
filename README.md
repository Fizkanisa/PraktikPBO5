# 📘 Praktik Input Output Java (Latihan A – D)

Repository ini berisi empat program latihan dasar **Input/Output (I/O)** di Java, mulai dari input sederhana di console hingga membaca dan menulis file biner.  
Seluruh kode berada dalam package `Praktik`.

---

## 🧩 Latihan A — Input Angka dan Penjumlahan

### 📄 File: `LatihanA.java`

### 🔍 Deskripsi
Program ini membaca dua angka dari pengguna melalui **keyboard**, kemudian menampilkan hasil penjumlahannya.

### 💡 Penjelasan Kode
- `Scanner sc = new Scanner(System.in);` digunakan untuk membaca input dari pengguna.  
- Program meminta dua bilangan: `angka pertama` dan `angka kedua`.  
- Setelah kedua input diterima, hasil penjumlahannya ditampilkan dengan:
  ```java
  System.out.println("Jumlah: " + (a + b));
- sc.close(); digunakan untuk menutup objek Scanner agar tidak terjadi memory leak.

## 🧮 Latihan B — Menghitung Jumlah Kata

### 📄 File: `LatihanB.java`

### 🔍 Deskripsi
Program ini membaca input berupa kalimat dari pengguna, kemudian menghitung jumlah kata dalam kalimat tersebut.

### 💡 Penjelasan Kode
- Menggunakan `BufferedReader` untuk membaca input string dari console.
- Program memeriksa apakah input kosong. Jika kosong, ditampilkan pesan “Tidak ada teks yang dimasukkan”.
- Pemisahan kata dilakukan dengan regex `\\s+` untuk memisahkan berdasarkan satu atau lebih spasi.
- Jumlah kata dihitung dengan `words.length`.

## 📑 Latihan C — Menghitung Frekuensi Kata dalam File

### 📄 File: `LatihanC.java`

### 🔍 Deskripsi
Program ini membaca teks dari file `input.txt`, menghitung seberapa sering setiap kata muncul, dan menuliskan hasilnya ke file `count.txt`.

### 💡 Penjelasan Kode
- Menggunakan `Files.newBufferedReader()` untuk membaca isi file baris demi baris.
- Setiap baris diproses:
  - Menghapus tanda baca dengan regex `[^a-zA-Z0-9\\s]`.
  - Mengubah semua huruf menjadi kecil dengan `.toLowerCase()`.
  - Memisahkan kata berdasarkan spasi dan menghitung frekuensinya menggunakan `HashMap`.
- Setelah semua kata dihitung, hasilnya ditulis ke file `count.txt` menggunakan `BufferedWriter`.

## 💾 Latihan D — Menyalin File Biner

### 📄 File: `LatihanD.java`

### 🔍 Deskripsi
Program ini digunakan untuk **menyalin file** dari satu lokasi ke lokasi lain (baik file teks maupun file biner seperti `.jpg`, `.png`, `.pdf`, dll).

### 💡 Penjelasan Kode
- Program dijalankan dengan dua argumen:
  - Argumen pertama: nama file sumber.
  - Argumen kedua: nama file tujuan.
- Menggunakan `FileInputStream` untuk membaca byte dari file sumber.
- Menggunakan `FileOutputStream` untuk menulis byte ke file tujuan.
- Buffer sebesar 8192 byte (8 KB) digunakan agar proses lebih efisien.
- Jika berhasil, akan muncul pesan “Copy selesai dari ... ke ...”.
- Jika gagal (misalnya file tidak ditemukan), program menampilkan pesan error di console.

---

**Nama: Fizka Khairunnisa**  
**Nim: L0324013**
---
