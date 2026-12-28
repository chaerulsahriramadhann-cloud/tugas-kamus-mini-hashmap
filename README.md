# tugas-kamus-mini-Inggris-Indonesia

Tugas Mata Kuliah Struktur Data — Implementasi java.util.HashMap pada Aplikasi GUI Java.

## Identitas Kelompok
* **Chaerul Sahri Ramadhan 1** (202510370110289)

## Deskripsi Fitur
1. **Penyimpanan Key-Value dengan `HashMap`:** Menggunakan `HashMap<String, String>` yang menyimpan 115 kosakata bahasa Inggris sebagai *Key* dan terjemahan bahasa Indonesia sebagai *Value* dengan kompleksitas pencarian rata-rata $O(1)$.
2. **Antarmuka GUI Interaktif (Java Swing):** Dilengkapi kolom input **Kata**, **kolom hasil Terjemahan**, serta tombol **Terjemahkan** (mendukungklik tombol maupun penekanan tombol `Enter`).
3. **Case-Insensitive Search:** Input otomatis diubah ke huruf kecil (`toLowerCase()`) dan dibersihkan dari spasi berlebih `(trim()`) agar pencarian tetap akurat meskipun pengguna mengetik huruf kapital.
4. **Penanganan Exception (`KataTidakDitemukanException`):** Apabila kata yang dicari tidak tersedia di dalam `HashMap` (`kamus.get(key) == null`), sistem melemparkan *Exception* dan menampilkan dialog peringatan **`Kata tidak ada di kamus`**.

## Screenshot Aplikasi

### 1. Tampilan Utama & Pencarian Berhasil
![Pencarian Berhasil] <img width="1844" height="961" alt="Screenshot 2026-12-23 224303" src="https://github.com/user-attachments/assets/6b16b996-eb4d-4756-9811-3dcd40c7ecff" />

### 2. Penanganan Exception (kata tidak ditemukan)
![Kata Tidak Ada Dikampus] <img width="1838" height="928" alt="Screenshot 2026-12-23 224324" src="https://github.com/user-attachments/assets/93241c72-e49a-4309-9c85-28138f2829d5" />

## Cara Menjalankan Progam
1. Pastikan Java Development Kit (JDK) sudah terinstal.
2. komplikasi kode sumber:
   ```bash 
   javac KamusMini.java
   
https://github.com/chaerulsahriramadhann-cloud/tugas-kamus-mini-hashmap.git
