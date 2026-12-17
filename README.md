# AP10 — Character Manager (TP10)

Aplikasi desktop Java Swing berbasis pola arsitektur MVC untuk menampilkan daftar karakter dengan penerapan tema terpusat melalui `AppTheme`.

## TP10

### Screenshot 
  ![Ss output v0.4](image.png)

*(Menampilkan 6 karakter: Aragon [Warrior, Lv 7], Merlin [Mage, Lv 5], Legolas [Archer, Lv 4], Thor [Warrior, Lv 3], Luna [Mage, Lv 8], dan Robin [Archer, Lv 1]. Karakter dengan level ≥ 5 ditampilkan dengan teks emas dan tebal.)*

### Mengapa Warna Disimpan di `AppTheme` (Bukan di `Character`)?
Warna dan pengaturan visual lainnya disimpan di class `AppTheme` pada layer View karena hal tersebut merupakan bagian dari tampilan aplikasi, bukan data inti karakter. Sementara itu, class `Character` berada di layer Model yang tugasnya hanya menyimpan data bisnis seperti nama, role, dan level. Dengan pemisahan ini sesuai konsep MVC, jika suatu saat tema warna atau font aplikasi ingin diubah, perubahan cukup dilakukan pada satu file `AppTheme` tanpa perlu menyentuh atau berisiko merusak kode `Character`.

### Dua Properti Tambahan yang Dipilih
1. **Border kartu terpisah (`CARD_BORDER` dengan `CompoundBorder`):** Menggabungkan garis tepi (`LineBorder`) dan ruang dalam (`EmptyBorder`) agar setiap kartu karakter terlihat tegas, rapi, dan memiliki jarak teks yang nyaman dibaca.
2. **Tooltip & status komponen (`setToolTipText` / `setEnabled`):** Memberikan informasi tambahan saat kursor diarahkan ke kartu dan penandaan status karakter sehingga tampilan utama tetap bersih tanpa menumpuk teks di layar.

### Analisis Properti & MVC (Bagian D)
- [Link Google Docs Bagian D](https://docs.google.com/document/d/1etHb7BdYv4dznOoKFZiQ8FwJtr02t3-92cbHQUkF0_w/edit?usp=sharing)