<<<<<<< HEAD
Wireframe tata letak aplikasi terdiri dari bagian atas untuk judul dan legenda warna role, bagian tengah berisi area scroll dengan kisi dua kolom kartu karakter, serta bagian bawah untuk status bar jumlah karakter dan versi aplikasi.
Struktur Panel Bersarang (Nested Panels) karna Aplikasi menggunakan mainPanel dengan BorderLayout sebagai kerangka utama jendela yang membagi layar menjadi tiga wilayah: NORTH, CENTER, dan SOUTH. Bagian NORTH diisi oleh headerPanel (BorderLayout) yang menempatkan judul di sisi kiri (WEST) dan legendPanel (BoxLayout sumbu-X) di sisi kanan (EAST). Bagian CENTER memuat JScrollPane yang membungkus characterPanel (GridLayout 2 kolom) berisi kartu-kartu karakter yang masing-masing disusun secara vertikal menggunakan BoxLayout sumbu-Y. Bagian SOUTH ditempati oleh statusBar (BorderLayout) untuk menampilkan jumlah total karakter di kiri dan label versi v0.5 di kanan.
Panel tambahan seperti headerPanel, legendPanel, dan statusBar digunakan untuk menyajikan keterangan warna role serta informasi ringkas tanpa memakan banyak ruang layar. Penggunaan null layout ditolak karena koordinatnya kaku saat jendela diubah ukurannya, sementara FlowLayout ditolak untuk daftar kartu karena akan menyusun kartu memanjang satu baris ke samping.
Berdasarkan pengamatan resize, pada ukuran default (620x420) dua kolom kartu tampil sejajar dengan scrollbar aktif sesuai prediksi. Saat diperkecil hingga batas minimum (500x350), kartu menyempit proporsional tanpa bertumpuk dan teks tetap terbaca utuh. Saat jendela dimaksimalkan (maximize), wilayah NORTH dan SOUTH melebar dengan tinggi tetap sementara CENTER meluas sehingga seluruh delapan kartu terlihat penuh tanpa perlu scroll.
https://docs.google.com/document/d/1H_pY486c3oFjghPtOtbyll9w1sazVwjt75jAtuOyQgg/edit?usp=sharing
=======
https://docs.google.com/document/d/1jZH21PpUvUPjpx11qUtP2Oir4yKLymJUE6fsH-Q74RE/edit?usp=sharing
>>>>>>> 1b97e98941e4a314cce7b0c393c9352b14a28cb7

