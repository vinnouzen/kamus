# Kamus Mini Inggris → Indonesia

Aplikasi GUI Java Swing untuk tugas kelompok Struktur Data Pertemuan 12. Kamus menyimpan 100 kosakata bahasa Inggris beserta artinya dalam bahasa Indonesia.

## Menjalankan di VS Code

1. Gunakan JDK 21 dan pasang **Extension Pack for Java** di VS Code.
2. Pilih **File → Open Folder** dan buka folder KamusMini yang berisi README ini.
3. Buka `src/KamusMini.java`, lalu klik **Run** di atas metode `main`.

Alternatif melalui terminal VS Code dari folder KamusMini:

```sh
java src/KamusMini.java
```

## Fitur dan tangkapan tampilan

### Mencari arti kata

Ketik kata bahasa Inggris, lalu tekan **Enter** atau klik **Cari**. Program mengabaikan spasi di awal dan akhir serta perbedaan huruf kapital. Contohnya, masukan `BoOk` menampilkan arti **buku** pada panel biru muda.

![Panel hasil pencarian book](docs/hasil.png)

### Peringatan kata tidak ditemukan

Jika kata belum terdaftar atau kolom dikosongkan, aplikasi menampilkan judul **Terjemahan tidak ditemukan** dan pesan **Kata tidak ada di kamus** pada panel jingga muda. Pengguna dapat langsung mengetik kata lain.

![Panel peringatan setelah mencari xyzabc](docs/peringatan.png)

## Penggunaan HashMap dan exception

Dalam `src/KamusMini.java`, setiap kata bahasa Inggris menjadi key dan terjemahannya menjadi value. Konstruktor mengisi `HashMap<String, String>` dengan `put()`. Metode `cariKata()` membersihkan masukan lalu mencari terjemahan menggunakan `kamus.get(kata)`. Ketika hasilnya `null`, program melempar `NoSuchElementException`. Blok `catch` menampilkan pesan pada panel hasil sehingga pencarian berikutnya tetap bisa dilakukan.
