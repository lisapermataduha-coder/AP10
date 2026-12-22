## TP12

### Wireframe
```text
+----------------------------------------------------+
| NORTH: My Characters (Header)                      |
+-------------------------------------+--------------+
| CENTER: Daftar Karakter (JScrollPane| EAST:        |
|  +--------------+  +--------------+ | Legenda Role |
|  | Kartu 1      |  | Kartu 2      | | [WARRIOR]    |
|  +--------------+  +--------------+ | [MAGE]       |
|  +--------------+  +--------------+ | [ARCHER]     |
|  | Kartu 3      |  | Kartu 4      | | (BoxLayout   |
|  +--------------+  +--------------+ |  Y_AXIS)     |
+-------------------------------------+--------------+
| SOUTH: Total Karakter: 8                      v0.5 |
+----------------------------------------------------+

Struktur Panel Bersarang
Aplikasi menggunakan BorderLayout sebagai layout utama (mainPanel) yang terbagi menjadi empat wilayah: NORTH untuk header judul, CENTER untuk JScrollPane berisi wrapperPanel dan grid karakter (GridLayout 2 kolom), EAST untuk legenda berbasis BoxLayout.Y_AXIS yang diturunkan dari CharacterType.values(), serta SOUTH untuk status bar. Daftar kartu diletakkan di wilayah NORTH dari wrapperPanel agar tinggi kartu tidak dipaksa melar saat jendela diperbesar. Sementara itu, komponen legenda menggunakan strut untuk jarak antar badge dan glue di bagian bawah agar semua item tetap rata atas.

Alasan Panel Tambahan dan Layout yang Ditolak
Saya menggunakan BoxLayout.Y_AXIS untuk panel legenda karena komponen disusun satu kolom dari atas ke bawah dengan ukuran alami masing-masing. Saya menolak GridLayout untuk legenda karena akan memaksa seluruh badge memiliki tinggi dan lebar yang seragam secara kaku serta memenuhi seluruh ruang vertikal EAST saat jendela dilebarkan.

Screenshot
![Awalbuka](<awal buka.png>)
![dilebarkan](lebar.png)
![di kecilkan](kecil.png)

Link Google Docs Bagian D
https://docs.google.com/document/d/1H_pY486c3oFjghPtOtbyll9w1sazVwjt75jAtuOyQgg/edit?tab=t.0