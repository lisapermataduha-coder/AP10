## TP14 — Form, Validasi Dua Lapis, & Mini-Challenge

### 1. Screenshot Pengujian
* **Error Nama Kosong:**
  ![alt text](<eror saat nama kosong.png>)
* **Error Nama Duplikat:**
  ![alt text](<eror saat nama duplikat.png>)
* **Sukses Menambahkan Karakter Baru:**
  ![alt text](<sukses tambah file baru.png>)

### 2. Dua Aturan Validasi Tambahan
1. **Batas maksimal 20 karakter di daftar (`MAX_CHARACTERS = 20`) — diletakkan di Model (`CharacterManager.addCharacter`)**
   * *Alasan:* Merupakan aturan bisnis yang menyangkut integritas data di seluruh aplikasi, bukan hanya dari form. Dengan meletakkannya di Model, data tetap terlindungi meskipun nanti berasal dari sumber lain (seperti file JSON).
2. **Larangan spasi ganda di tengah nama (`name.contains("  ")`) — diletakkan di View (`CharacterFormPanel.validateName`)**
   * *Alasan:* Merupakan aturan kerapian format input dari pengguna di antarmuka form agar umpan balik bisa diberikan secepat mungkin secara *inline* sebelum objek `Character` dibuat.

### 3. Tabel Uji (8 Kasus)
| Input (Nama / Role / Level) | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
| :--- | :--- | :--- | :--- |
| `""` / Warrior / 10 | Ditolak: `Nama wajib diisi` | Ditolak: `Nama wajib diisi` | View (`CharacterFormPanel`) |
| `"Al"` / Warrior / 10 | Ditolak: `Nama harus 3-20 karakter` | Ditolak: `Nama harus 3-20 karakter` | View (`CharacterFormPanel`) |
| `"Luffy123"` / Warrior / 10 | Ditolak: `Nama hanya huruf dan spasi` | Ditolak: `Nama hanya huruf dan spasi` | View (`CharacterFormPanel`) |
| `"Sanji  K"` / Fighter / 10 | Ditolak: `Nama tidak boleh spasi ganda` | Ditolak: `Nama tidak boleh spasi ganda` | View (`CharacterFormPanel`) |
| `"Arjuna"` (duplikat) / Warrior / 15 | Ditolak: `Nama sudah dipakai` | Ditolak: `Nama sudah dipakai` | View (`CharacterFormPanel` via `isNameTaken`) |
| `"Noni"` / Mage / 75 | Ditolak: `Level Mage maksimal 60` | Ditolak: `Level Mage maksimal 60` | Model (`Character`) |
| Karakter ke-21 valid | Ditolak: `Daftar penuh (maksimal 20 karakter)` | Ditolak: `Daftar penuh (maksimal 20 karakter)` | Model (`CharacterManager`) |
| `"Robin"` / Mage / 45 | Berhasil disimpan & tampil di daftar | Berhasil disimpan & tampil di daftar | Lolos validasi View & Model |

### 4. Kompromi Sementara (Arsitektur)
Pada Sprint ini, `CharacterFormPanel` masih menggunakan `ActionListener` minimal (lambda langsung ke `onSave()`) dan memanggil `manager.addCharacter(...)` secara langsung dari kelas View. Pendekatan ini dipilih sementara agar fokus pembelajaran tetap pada alur validasi dua lapis dan umpan balik *inline* tanpa memperumit struktur kelas di awal. Nantinya, komunikasi ini akan dipisahkan ke kelas **Controller** khusus agar View benar-benar terbebas dari logika pemanggilan Model.

### 5. Link Analisis Google Docs (Bagian D)
[Link Google Docs Analisis Input & Validasi (Bagian D)](https://docs.google.com/document/d/1H6oP4E8Wci7JuyCfH1VAGlXracMO5IJN_p6fy-SWI4s/edit?usp=sharing)

