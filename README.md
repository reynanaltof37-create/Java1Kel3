# Praktikum 4 — Perulangan (Looping)

## A. Tugas Pendahuluan

### 1. Karakter masing-masing jenis perulangan

- **for** — dipakai kalau jumlah perulangan sudah diketahui/pasti sejak awal.
  Struktur `for(inisialisasi; kondisi; increment)` membuat ketiga bagian
  kontrol perulangan terkumpul di satu baris.
- **while** — kondisi dicek dulu di awal, baru badan perulangan dijalankan.
  Kalau kondisi awal sudah false, blok kode di dalamnya tidak pernah
  dijalankan sama sekali. Cocok untuk perulangan yang jumlahnya belum pasti.
- **do-while** — kebalikan dari while: badan perulangan dijalankan dulu
  minimal satu kali, baru kondisi dicek di akhir. Cocok kalau butuh
  eksekusi minimal 1x sebelum mengecek kondisi.

`break` menghentikan perulangan sepenuhnya, sedangkan `continue` hanya
melompati sisa iterasi saat itu dan lanjut ke iterasi berikutnya.

### 2 & 3
Lihat `Soal2_TigaPerulangan.java` dan `Soal3_BreakContinue.java`.

Output soal 3:
```
1
2
4
5
6
```
Angka 3 dilewati oleh `continue`, dan loop berhenti total saat `angka == 7`
karena `break`, sehingga 7–10 tidak pernah diproses.

## B. Tugas Praktikum
Setiap nomor kode ada di file terpisah:

| No | File |
|----|------|
| 1  | B1_soal4_JumlahBilangan.java |
| 2  | B2_PerhitunganAngka.java |
| 3  | B3_GanjilGenap.java |
| 5  | B5_soal4_SegitigaBintang.java |
| 6A | B6_PolaA_SegitigaTerbalik.java |
| 6B | B6_PolaB_DuaSegitiga.java |
| 8  | B8_Grade5_BreakContinueLabel.java |

### Penjelasan no.4 (soal4 — jumlah bilangan)
Program punya variabel `jml` diinisialisasi 0 sebagai penampung hasil
penjumlahan. Loop `for` berjalan dari `i=1` sampai `i<=10`, tiap iterasi
`i` ditambahkan ke `jml`. Setelah loop selesai, `jml` (=55) dicetak.

### Penjelasan no.7 (pola bintang)
Program memakai dua perulangan bersarang (nested loop). Loop luar (`i`)
mengontrol jumlah baris, loop dalam (`j`) mengontrol jumlah bintang per
baris sesuai nilai `i`. `System.out.println()` dipanggil tiap akhir
baris agar baris berikutnya dimulai baru.

## C. Kesimpulan

1. Java menyediakan tiga struktur perulangan (for, while, do-while) dengan
   karakter berbeda — pemilihannya tergantung apakah jumlah iterasi sudah
   pasti atau tidak, dan apakah badan loop wajib dijalankan minimal sekali.
2. `break` dan `continue` (termasuk versi berlabel) memberi kontrol lebih
   halus atas alur perulangan, terutama berguna pada nested loop.
3. Perulangan bersarang adalah teknik penting untuk membangun pola dua
   dimensi seperti segitiga bintang.
4. Perulangan bisa dikombinasikan dengan operator sisa bagi (%) untuk
   memfilter data (genap/ganjil), dan dengan input dari Scanner (konsol)
   maupun JOptionPane (dialog box).
