# THE LEMON PROTOCOL

> **Dystopian Medical Ethics Triage Simulator & Interactive Console Novel**  
> **Project Pemrograman Berorientasi Objek (PPBO)** | **Java 17+ (CLI & Windows `.exe`)**  
> **Durasi:** ±15–20 Menit | **Ending:** 6 Cabang + *New Game+*

---

## 1. Sinopsis Singkat

Tahun 2053. Wabah spora parasit **Timber Heart** mengubah jantung dan saraf manusia menjadi serat kayu keras (*The Hollow*). Kamu berperan sebagai **Julian Mercer (#04-K)**, petugas medis di **Benteng Sektor 04**, yang bekerja demi mengirim filter udara untuk adiknya, **Alice Mercer**, di Distrik Luar.

---

## Screenshot Tampilan Game

| Menu Utama (`THE LEMON PROTOCOL`) | Prolog |
|:---:|:---:|
| ![Menu Utama](screenshots/01_start_menu.png) | ![Prolog 4-Zona](screenshots/02_prologue_4zone.png) |

| Triase 4-Zona & Cek Kondisi | Chapter 1  |
|:---:|:---:|
| ![Triase 4-Zona](screenshots/03_triage_4zone.png) | ![Chapter 1 Triase](screenshots/04_chapter1_triage.png) |

---

## 2. Tutorial & Cara Bermain

### Tampilan Layar (4-Zona)
- **Kiri Atas (Frame Karakter):** Potret ASCII pasien/pembicara (berubah sesuai kondisi infeksi).
- **Sebelah Karakter (Obrolan):** Transkrip percakapan interkom secara langsung.
- **Tengah (Detail Informasi & Log):** Identitas, suhu, detak jantung, % infeksi kayu, berkas sosial, dan log aktivitas.
- **Kanan (Menu Tindakan):** Daftar aksi yang digerakkan langsung tanpa perlu menekan Enter berulang kali.

### Kontrol Navigasi
| Tombol | Fungsi |
|---|---|
| `W` / `S` atau `Panah Atas` / `Bawah` | Geser pilihan menu ke atas / bawah |
| `A` / `D` atau `Panah Kiri` / `Kanan` / `Tab` | Pindah bilik pasien (`Bilik 01`, `02`, `03`, ...) |
| `Enter` / `Space` | Jalankan aksi yang sedang disorot (`>`) |
| `V` | **Cek Kondisi Pasien** (suhu, detak jantung, % infeksi) |
| `I` | **Baca Berkas Pasien** (latar belakang sosial) |
| `O` | **Ajak Ngobrol** (buka 3 topik dialog: kronologi, empati, atau interogasi) |
| `E` | **Suntik Obat** (muncul setelah `V` dan `I` dilakukan) |
| `L` | **Bakar** (muncul setelah `V` dan `I` dilakukan) |
| `K` / `P` | Cek pesan masuk (`K`) & baca surat Alice (`P`) |
| `N` / `G` | Buka menu catatan (`N`) & simpan game (`G`) |

---

## 3. Arsitektur OOP & Diagram Kelas (UML)

- **Abstraction & Inheritance:** `Character` $\to$ `Player`, `Patient`, `NPC`; `Patient` $\to$ `InfectedPatient`, `VIPPatient`; `Chapter` $\to$ `Chapter0Prologue` s/d `Chapter5May`.
- **Polymorphism & Interface:** `TerminalCommand` diimplementasikan oleh seluruh command (`ApproveCommand`, `LemonCommand`, `MonitorCellCommand`, `ScanVitalsCommand`, `SaveCommand`, dll.) dan dieksekusi polimorfik oleh `CommandProcessor`.
- **Encapsulation:** Seluruh atribut entity bersifat `private` dengan validasi pada *getter/setter*.
- **Association & Composition:** `Game` memiliki `Player`, `Terminal`, `GameState`, `CommandProcessor`, dan `ActionPanel`; `Chapter` memiliki `List<Patient>`.

[![Architecture diagram](https://gitdiagram.com/diagram-badge.svg)](https://gitdiagram.com/millysean0/lemonp?utm_source=readme&utm_medium=badge)

---

## 4. Cara Menjalankan

1. **Kompilasi (CMD / PowerShell / Terminal):**
   ```bash
   javac --release 17 -encoding UTF-8 -d bin -sourcepath src src/Main.java
   ```
2. **Jalankan:**
   - **PowerShell:**
     ```powershell
     java "-Dfile.encoding=UTF-8" -cp bin Main
     ```
   - **CMD / Linux / macOS:**
     ```bash
     java -Dfile.encoding=UTF-8 -cp bin Main
     ```

