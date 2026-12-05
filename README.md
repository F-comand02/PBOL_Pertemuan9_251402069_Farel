# 🐾 Galeri Hewan — Praktikum PBOL Pertemuan 9

**Aplikasi desktop interaktif berbasis Java Swing (`JFrame`) untuk menampilkan galeri hewan lengkap dengan menu bar, event mouse, tombol sapaan, dan konfirmasi keluar.**

## Identitas Mahasiswa

| Keterangan | Detail |
| :--- | :--- |
| **Nama** | Farel Yamotaro Hia |
| **NIM** | `251402069` |
| **Mata Kuliah** | Praktikum Pemrograman Berorientasi Objek Lanjutan (PBOL) |
| **Topik** | Pertemuan 9 — *Menus, Mouse Events & Project Preparation* |

## Fitur Utama

- **Pengaturan Jendela (`JFrame`)** — Ukuran `750 × 480` piksel, tampil otomatis di tengah layar, menggunakan `BorderLayout`, dan memakai *Look and Feel* bawaan sistem operasi agar tampilan tombol serta dialog terlihat native.
- **Kartu Hewan Reusable** — Tiga kartu (**Anjing**, **Kucing**, **Hamster**) dibangun lewat satu method terpusat `buatKartuHewan()` dengan gambar berskala `190 × 190` piksel (*scaled*, bukan dipotong).
- **Fallback Gambar Aman** — Jika file gambar tidak ditemukan di folder project, aplikasi tetap berjalan tanpa error dan menampilkan kotak abu-abu `[nama file tidak ditemukan]`.
- **Tombol Sapa Semua (`Sapa Mereka!`)** — Membentang penuh di bagian bawah jendela dengan teks tebal, kursor tangan, dan dialog sapaan empat baris.
- **Konfirmasi Keluar Terpusat** — Tombol `X` pada jendela (`WindowAdapter`) dan menu **File → Keluar** memanggil satu method `konfirmasiKeluar()` yang sama dengan dialog Ya/Tidak.

## Interaksi Mouse & Menu

### Event Mouse pada Gambar (`MouseAdapter`)

| Event | Perilaku Aplikasi |
| :--- | :--- |
| **Hover Masuk (`mouseEntered`)** | Gambar diberi border biru, teks suara berubah biru dengan tambahan `!` (contoh: `Guk Guk!`), dan latar kartu tersorot biru lembut. |
| **Hover Keluar (`mouseExited`)** | Border, warna teks, latar kartu, dan teks suara kembali ke kondisi semula. |
| **Klik Kiri (`mouseClicked`)** | Membuka dialog `"Sapa <nama hewan>"` dengan kalimat sapaan unik dari masing-masing hewan. |
| **Klik Kanan (`JPopupMenu`)** | Membuka menu konteks berisi opsi **Sapa** dan **Info** (fakta singkat hewan). |

### Menu Bar & Shortcut Keyboard

| Menu | Item | Shortcut | Aksi |
| :--- | :--- | :---: | :--- |
| **File** (`Alt+F`) | Sapa Semua Hewan | `Ctrl + S` | Menampilkan dialog `"Semua hewan senang disapa olehmu!"` |
| **File** (`Alt+F`) | Keluar | `Ctrl + Q` | Menjalankan dialog konfirmasi keluar |
| **Bantuan** (`Alt+B`) | Cara Interaksi | `F1` | Menampilkan dialog **Petunjuk** berisi 3 poin cara penggunaan |

## Improvisasi Desain & Teknik JFrame

- **Ikon Jendela Kustom** — Ikon tapak kaki hewan `32 × 32` piksel digambar langsung menggunakan `BufferedImage` dan `Graphics2D` (*anti-aliasing* aktif) tanpa bergantung pada file ikon eksternal.
- **Shortcut & Mnemonic Keyboard** — Akses cepat ke seluruh menu menggunakan `KeyStroke` dan `KeyEvent`.
- **Popup Menu Klik Kanan** — Interaksi tambahan di tiap gambar untuk melihat fakta unik masing-masing hewan.
- **Efek Hover Kartu & Tooltip** — Sorotan warna lembut pada kartu dan tooltip informatif saat kursor diarahkan ke gambar maupun tombol.

## Struktur Project

```text
PBOL_Pertemuan9_251402069_Farel-Yamotaro-Hia/
├── src/
│   └── main/
│       └── java/
│           └── GaleriHewan.java
├── dog.jpg
├── cat.jpg
├── hamster.jpg
├── pom.xml
├── .gitignore
└── README.md
```

## Cara Menjalankan

1. **Clone repository ini:**
   ```bash
   git clone https://github.com/F-comand02/PBOL_Pertemuan9_251402069_Farel-Yamotaro-Hia.git
   ```
2. Buka folder project di **IntelliJ IDEA** (Maven akan otomatis mengenali `pom.xml`).
3. Pastikan file `dog.jpg`, `cat.jpg`, dan `hamster.jpg` berada di folder root project.
4. Buka `src/main/java/GaleriHewan.java`, lalu klik tombol **Run** (`▶`) pada method `main`.
