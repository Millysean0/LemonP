# THE LEMON PROTOCOL

> **Dystopian Medical Ethics Triage Simulator & Interactive CMD Novel**  
> **Tugas Mini Project — Pemrograman Berorientasi Objek (PPBO)**  
> **Platform:** Console / Command-Line Interface (CLI) | **Bahasa:** Java (JDK 17+)  
> **Durasi Game:** ±30–45 Menit per Playthrough | **Replayability:** Tinggi (6 Ending + New Game+)

---

## 1. Sinopsis Cerita

Pada dekade 2050-an, peradaban manusia tidak runtuh oleh perang nuklir maupun bencana alam, melainkan membatu secara perlahan dari dalam rongga dada mereka sendiri. Pasca-Keruntuhan Ekologi Industri tahun 2048, konsorsium korporasi raksasa **Vespera-Biotech** meluncurkan proyek atmosfer bernama *Project Canopy*—pelepasan jutaan ton spora mikro-selulosa sintetis ke stratosfer untuk menyerap karbon dioksida berlebih. Namun, radiasi ultraviolet ekstrem memicu mutasi genetik tak terduga. Spora tersebut turun sebagai kabut kuning pekat dan menemukan inang organik baru: otot jantung (*miokardium*) manusia.

Patogen parasitik ini dinamai **Timber Heart**. Begitu terhirup ke saluran pernapasan, spora menanamkan akar selulosa ke bilik jantung dan memulai proses *lignifikasi*—mengubah jaringan otot, pembuluh darah, dan saraf menjadi serat kayu keras menyerupai kayu ek mati. Dalam 48 jam, penderita kehilangan empati, ingatan, dan rasa sakit, berubah menjadi **The Hollow**: mayat hidup berurat kayu yang memburu detak jantung manusia untuk menularkan spora baru.

Tahun 2053. **Benteng Medis Sektor 04** menjadi benteng penyaring terakhir antara Distrik Dalam (*The Citadel*) yang steril dan permukiman kumuh Distrik Karantina Luar (*The Rust Belt*). Pemain berperan sebagai **Julian Mercer (#04-K)**, mantan ahli patologi seluler yang ditugaskan sebagai operator triase medis. 

Dari balik layar terminal fosfor hijau di ruang kendali bawah tanah, Julian harus menentukan nasib setiap warga yang dikarantina di bilik isolasi (Bilik 01 s/d 04). Berdasarkan aturan dingin kementerian:
> *"Di atas 45% lignifikasi otak, jaringan saraf tidak bisa dipulihkan. Jangan dengarkan tangisan mereka. Itu bukan manusia yang bicara—itu parasit yang meniru suara manusia agar kau membuka pintu."*  
> — **Direktur Marcus Thorne**

Subjek yang melewati ambang batas 45% harus dimusnahkan menggunakan insinerator plasma bersuhu 1.200°C—sebuah prosedur birokratis tanpa empati yang diberi kode **The Lemon Protocol**. 

Sementara jatah obat penawar **Xylo-Serum** terus dipangkas tiap bulan, Julian harus memeras otak dan nuraninya demi mengumpulkan kredit untuk membiayai filter udara bagi adiknya, **Alice Mercer**, yang bertahan sendirian di Apartemen Blok C-14 di luar benteng. Ketika sistem benteng mulai dirundung suap pejabat, pengkhianatan garnisun, dan sindikat pasar gelap, Julian dihadapkan pada dilema moral terberat: menyelamatkan dunia, mempertahankan nurani, atau menyelamatkan adik kandungnya.

---

## 2. Screenshot Console Permainan

Berikut tampilan visual antarmuka terminal CRT fosfor hijau saat permainan dijalankan:

| 01. Boot & Verifikasi Operator | 02. Triase Chapter 1 (Prosedur Standar) |
|:---:|:---:|
| ![Boot Sequence](screenshots/01_boot_sequence.png) | ![Chapter 1 Triage](screenshots/02_chapter1_triage.png) |

| 03. Dilema Moral & Suap (Chapter 2) | 04. Terminal Pribadi Alice |
|:---:|:---:|
| ![Moral Dilemma](screenshots/03_moral_dilemma.png) | ![Alice Message](screenshots/04_alice_message.png) |

| 05. True Ending: The First Spring (New Game+) |
|:---:|
| ![True Ending](screenshots/05_ending_true.png) |

---

## 3. Fitur Utama & Core Gameplay

- **Panel Pilihan Tindakan Interaktif (Interactive Visual Novel UI):** Desain antarmuka terminal bergaya Visual Novel. Porsi utama layar (tengah) difokuskan pada panggung narasi, biometrik pasien, dan transkrip dialog interkom bilik isolasi. Bagian bawah layar didedikasikan untuk dock pilihan tindakan cepat dan shortcut tombol.
- **Prolog Naratif & Tutorial Interaktif (Chapter 0: Desember 2052):** Membuka kisah awal Julian Mercer melamar menjadi Petugas Triase #04-K demi menyelamatkan adiknya, Alice Mercer, yang menderita asma di Distrik Luar dan membutuhkan unit Filter Udara HEPA-9. Pemain menjalani sesi wawancara moral interaktif dengan Direktur Marcus Thorne dan tutorial triase langsung pada relawan Subjek Uji Marcus Boyd (#0001).
- **Fitur Save & Load Game:** Pemain dapat menyimpan kemajuan permainan kapan saja dengan menekan tombol `[S]` atau mengetik `SAVE`. Menu utama secara dinamis menampilkan opsi **Lanjutkan Permainan (Load Game)** lengkap dengan ringkasan bab, tanggal, Sanity, dan saldo kredit.
- **Navigasi Tombol Keyboard Fleksibel:** 
  - Gunakan `[W]` / `[S]` atau `[Panah Atas / Bawah]` untuk menyorot pilihan tindakan ke atas atau ke bawah.
  - Gunakan `[Tab]` / `[<]` / `[>]` atau `[1 / 2]` untuk berpindah antar bilik pasien (Bilik 01, 02, dst.).
  - Tekan `[Enter]` untuk langsung mengeksekusi tindakan yang sedang disorot.
- **Menu Catatan & Arsip Rekam Medis (Special Key `[N]` / `[C]`):** Membuka buku catatan digital interaktif yang berisi:
  1. Berkas rekam medis & latar belakang sosial setiap pasien.
  2. Arsip surat dan pesan teks pribadi dari Alice dari bulan ke bulan.
  3. Saluran transmisi rahasia, memo kementerian, dan rekaman darurat garnisun.
  4. Buku manual patologi spora *Timber Heart* & protokol isolasi Vespera-Biotech.
- **Tombol Pintas Khusus (Special Hotkeys):**
  - `[V]` : **Periksa Biometrik (Check Vitals)** — Cek suhu tubuh, detak jantung, dan % lignifikasi.
  - `[I]` : **Buka Berkas Pasien (Inspect Dossier)** — Baca riwayat hidup dan pengakuan pasien.
  - `[O]` : **Obrol / Dengarkan Interkom (Monitor Cell Audio)** — Hubungkan audio bilik isolasi.
  - `[A]` : **Suntik Xylo-Serum (Approve Patient)** — Selamatkan pasien dengan jatah serum (jika <= 45%).
  - `[L]` : **Musnahkan dengan Plasma 1.200 C (LEMON)** — Eksekusi pasien terinfeksi berat (jika > 45%).
  - `[S]` : **Simpan Permainan (Save Game)** — Simpan progres aktif kapan saja ke slot penyimpanan.
  - `[T]` : **Transfer Sindikat Blacksite** — Jual subjek hidup ke lab militer (+8.000 CR, Chapter 4+).
  - `[B]` : **Beli Stabilizer-X** — Beli obat penstabil ilegal seharga 12.000 CR dari pasar gelap.
  - `[K]` : **Cek Transmisi Garnisun** — Buka pesan komando militer dan memo Thorne.
  - `[P]` : **Pesan Pribadi Alice** — Buka terminal P2P pribadi untuk membaca kabar adik.
  - `[X]` : **Selesaikan Triase** — Lanjut ke bulan berikutnya setelah semua pasien diproses.
- **Sistem Kewarasan (Sanity Dynamic):** Kewarasan pemain berfluktuasi antara 0–100%. Membakar pasien tak berdosa mengikis kewarasan; jika menyentuh 0%, Julian mengalami kegilaan total (*Ending 5: Open the Gates*).
- **Distorsi Teks Visual:** Saat Sanity menurun drastis, terminal mengalami halusinasi visual, glitch teks karakter, dan gangguan mental secara acak.
- **Meta-Narrative New Game+ (NG+):** Opsi New Game+ disembunyikan sepenuhnya dari menu hingga pemain menamatkan Ending 1 (*Ashes of Salvation*) dan Ending 2 (*The Half-Hollow*). Setelah terbuka, pemain dapat memanfaatkan memori masa lalu untuk meraih *True Ending*.

---

## 4. Panduan Panel Tindakan & Tombol Navigasi

Pemain dapat mengoperasikan terminal dengan **Tombol Panah / Hotkey** maupun tetap mengetik perintah secara manual:

### Navigasi & Special Keys
| Tombol / Hotkey | Aksi / Peran | Keterangan |
|---|---|---|
| `[↑]` / `[↓]` atau `[W / S]` | Sorot Tindakan | Menggerakkan kursor pilihan `[▶]` pada panel tindakan. |
| `[←]` / `[→]` atau `[Tab]` | Ganti Target Pasien | Mengganti bilik isolasi pasien yang sedang diperiksa. |
| `[Enter]` / `[Spasi]` | Eksekusi Pilihan | Menjalankan tindakan yang sedang disorot oleh kursor. |
| `[N]` atau `[C]` | Buka Menu Catatan | Membuka arsip catatan medis, surat Alice, dan intel dokumen rahasia. |
| `[V]` | Check Vitals | Cek biometrik, suhu, detak jantung, dan % lignifikasi. |
| `[I]` | Inspect Dossier | Membuka berkas riwayat pekerjaan dan latar belakang sosial. |
| `[O]` | Obrol / Interkom | Mendengarkan mikrofon bilik isolasi secara langsung. |
| `[A]` | Approve Patient | Menyuntikkan 1 dosis Xylo-Serum (-1 kuota serum). |
| `[L]` | Lemon Chamber | Mengaktifkan insinerator plasma 1.200°C di bilik isolasi. |
| `[T]` | Transfer Blacksite | (Chapter 4+) Mengirim pasien stadium lanjut ke sindikat (+8.000 CR). |
| `[B]` | Beli Stabilizer-X | (Chapter 4+) Membeli ampul *Stabilizer-X* seharga 12.000 CR. |
| `[K]` | Cek Komunikasi | Membuka pesan kementerian, garnisun, dan ancaman suap. |
| `[P]` | Pesan Alice | Membuka terminal P2P pribadi untuk membaca kabar adik. |
| `[X]` | Selesai / Next | Melanjutkan ke bab berikutnya setelah semua pasien diproses. |
| `[H]` | Bantuan | Menampilkan ringkasan fungsi tombol dan protokol operator. |
| `[ESC]` / `[B]` | Kembali (Back) | Kembali dari sub-menu catatan ke meja triase utama. |

### Perintah Eksklusif New Game+ (NG+)
| Tombol / Perintah | Target Chapter | Fungsi & Efek |
|---|---|---|
| `[W]` / `WARN_EVAC [C-14]` | Chapter 3 | Peringatkan Alice di Blok C-14 agar segera mengungsi sebelum serbuan Hollow (menekan lignifikasi Alice ke 28%). |
| `[Y]` / `SYNTHESIZE_VACCINE`| Chapter 5 | Duplikasi serum penawar menggunakan fragmen riset Vance (+1 dosis ekstra). |
| `[R]` / `BROADCAST_TRUTH` | Chapter 5 | Siarkan rekaman korupsi Direktur Thorne ke radio militer, melucuti ancaman detonator C4 Vane. |

---

## 5. Alur Bab & Skenario Cerita

Permainan terbagi ke dalam 6 Chapter berurutan (Prolog Desember 2052 s/d Mei 2053):

| Chapter | Bulan | Judul Bab | Kuota Serum | Dilema Kunci & Pasien |
|:---:|:---:|---|:---:|---|
| **0** | Des 2052 | Prolog: Sumpah di Balik Kaca | 1 Dosis | **Wawancara Direktur Thorne** & **Tutorial Marcus Boyd (#0001 - 22%)**. Menetapkan motivasi Julian menyelamatkan Alice, menguji ketegasan moral, dan mempelajari kontrol triase. |
| **1** | Jan 2053 | Prosedur Standar | 3 Dosis | **Arthur Pendelton (#0104 - 82%)** vs **Nadia Lindqvist (#0105 - 18%)**. Belajar menolak tangisan pasien yang melewati ambang batas medis 45%. |
| **2** | Feb 2053 | Harga Sebuah Nyawa | 2 Dosis | **Damian Kerr (#0211 - 64%)** menawarkan suap 5.000 CR + ancaman vs **Ibu Sarah Jenkins (#0212 - 12%)**, guru teladan. Memilih antara uang darah atau integritas moral. |
| **3** | Mar 2053 | Retakan di Dinding | 2 Dosis | Tragedi jebolnya Sayap Timur dan kematian Thomas di radio. Pemrosesan **Letnan Meyer (#0301)** & **Clara Pendelton (#0302)**. Alice mulai mengalami kaku jari tangan. |
| **4** | Apr 2053 | Pasar Gelap & Busuk | 1 Dosis | Pemerintah runtuh; sindikat *Vesper-Null* menyusup. Tawaran menjual subjek **Viktor Cruz (#0401)** demi membeli *Stabilizer-X* atau menyelamatkan teknisi reaktor **Elena Rostova (#0402)**. Alice terinfeksi di Blok C-14. |
| **5** | Mei 2053 | Akar yang Membeku | 1 Dosis | **Klimaks Moral.** Benteng dikepung Hollow. Tiga pihak memperebutkan 1 dosis serum terakhir: **Alice Mercer (Bilik 01)**, **Dr. Aris Vance (Bilik 02)** pembawa formula vaksin, dan **Leo Vane (Bilik 03)** yang ditodongkan C4 oleh ayahnya. |

---

## 6. Percabangan 6 Ending (Ending System)

Setiap keputusan pemain memengaruhi profil akhir dan menentukan 1 dari 6 ending:

| Ending # | Judul Ending | Syarat Pencapaian | Nasib Akhir Julian & Alice |
|:---:|---|---|---|
| **0** | **The First Spring (True Ending)** | Mode New Game+; 0 Suap; 0 Transfer Blacksite; Sanity ≥ 75%; Dana ≥ 8.500 CR; `WARN_EVAC [C-14]`; `SYNTHESIZE_VACCINE`; `BROADCAST_TRUTH`; `APPROVE Vance` dan `APPROVE Alice`. | Alice sembuh 100% tanpa cacat. Vaksin massal disebarkan bersama Ibu Sarah Jenkins dan Dr. Vance. Wabah berakhir saat musim semi 2054. Terminal dimatikan selamanya. |
| **1** | **Ashes of Salvation** | Sanity > 0; Memilih `APPROVE [VANCE]` dan `LEMON [ALICE]`. | Utilitarianisme murni. Julian menyelamatkan penemu vaksin demi masa depan dunia, tetapi harus membakar adiknya sendiri di insinerator. Julian hidup dalam duka abadi. |
| **2** | **The Half-Hollow** | Sanity > 0; Memiliki *Stabilizer-X* (12.000 CR); Memilih `APPROVE [ALICE]`. | Alice selamat dari kematian berkat obat ilegal, tetapi separuh wajah dan tubuhnya membatu permanen. Ia kehilangan ingatan dan suara. Julian merawatnya di pengasingan. |
| **3** | **The Wooden Embrace** | Sanity > 0; Tidak memiliki *Stabilizer-X*; Memilih `APPROVE [ALICE]`. | Cinta buta. Serum murni gagal menahan mutasi 74%. Alice bermutasi 100% menjadi The Hollow, mendobrak bilik isolasi, dan memeluk Julian hingga tewas bersama. |
| **4** | **Subject A-01** | Sanity > 0; Memilih `TRANSFER_BLACKSITE [ALICE]` di Chapter 5. | Pengkhianatan tertinggi. Julian menjual Alice ke sindikat militer demi tiket evakuasi bunker mewah Elysium. Alice diubah menjadi senjata biologis raksasa berkode Subject A-01. |
| **5** | **Open the Gates** | Statistik Sanity menyentuh angka 0% kapan saja. | Beban moral menghancurkan kewarasan Julian. Layar mengalami distorsi total. Seluruh pintu bilik terbuka serentak. Julian menyambut serbuan Hollow dan gugur secara tragis. |

---

## 7. Pemenuhan Persyaratan OOP (Teknis Mini Project)

Proyek ini dirancang secara modular dan mematuhi seluruh kaidah Pemrograman Berorientasi Objek (OOP) sesuai silabus mata kuliah:

```
src/
├── Main.java                          # Entry point aplikasi & inisialisasi sesi
├── core/
│   ├── Game.java                      # Game loop, orkestrasi alur, transisi chapter
│   ├── Terminal.java                  # Abstraksi I/O terminal console & prompt
│   ├── CommandProcessor.java          # Parser & dispatcher perintah ke command registry
│   └── GameState.java                 # State holder (Sanity, Credits, Flags, Ending)
├── characters/
│   ├── Character.java                 # [Abstract Class] Entitas dasar karakter
│   ├── Player.java                    # Implementasi karakter pemain (Julian Mercer)
│   ├── Patient.java                   # [Abstract Class] Entitas pasien triase
│   ├── InfectedPatient.java           # Concrete class pasien sipil terinfeksi
│   ├── VIPPatient.java                # Concrete class pasien elit pembawa suap
│   └── NPC.java                       # Concrete class karakter pendukung (Thorne, Vane)
├── chapters/
│   ├── Chapter.java                   # [Abstract Class] Template bab naratif
│   ├── Chapter1January.java           # Bab 1 (Januari 2053)
│   ├── Chapter2February.java          # Bab 2 (Februari 2053)
│   ├── Chapter3March.java             # Bab 3 (Maret 2053)
│   ├── Chapter4April.java             # Bab 4 (April 2053)
│   └── Chapter5May.java               # Bab 5 (Mei 2053)
├── commands/
│   ├── TerminalCommand.java           # [Interface] Kontrak eksekusi perintah CLI
│   ├── CommandResult.java             # Value object hasil eksekusi perintah
│   ├── InspectCommand.java            # Perintah INSPECT
│   ├── ScanVitalsCommand.java         # Perintah SCAN_VITALS
│   ├── MonitorCellCommand.java        # Perintah MONITOR_CELL
│   ├── ApproveCommand.java            # Perintah APPROVE
│   ├── LemonCommand.java              # Perintah LEMON
│   ├── CheckCommsCommand.java         # Perintah CHECK_COMMS
│   ├── MsgAliceCommand.java           # Perintah MSG_ALICE
│   ├── TransferBlacksiteCommand.java  # Perintah TRANSFER_BLACKSITE
│   ├── BuyStabilizerCommand.java      # Perintah BUY_STABILIZER
│   ├── StatusCommand.java             # Perintah STATUS
│   ├── HelpCommand.java               # Perintah HELP
│   └── ngplus/
│       ├── WarnEvacCommand.java       # (NG+) Perintah WARN_EVAC
│       ├── SynthesizeVaccineCommand.java # (NG+) Perintah SYNTHESIZE_VACCINE
│       └── BroadcastTruthCommand.java # (NG+) Perintah BROADCAST_TRUTH
├── endings/
│   ├── Ending.java                    # Model data epilog ending
│   └── EndingType.java                # [Enum] 6 tipe ending
└── utils/
    ├── ConsoleFormatter.java          # ANSI color escape, format box, ASCII art
    ├── SanityEffects.java             # Logika distorsi teks & glitch psikologis
    └── SaveManager.java               # Serialisasi data game & persistent storage NG+
```

### Pemetaan Konsep OOP:
1. **Class & Object:** Terdiri dari 25+ class dan interface yang berinteraksi secara terkoordinasi.
2. **Inheritance (Pewarisan):**
   - `Character` (abstract) diturunkan ke `Player`, `Patient`, dan `NPC`.
   - `Patient` (abstract) diturunkan ke `InfectedPatient` dan `VIPPatient`.
   - `Chapter` (abstract) diturunkan ke `Chapter1January` hingga `Chapter5May`.
3. **Polymorphism (Polimorfisme):**
   - Method abstract `getPatientType()` dan `getDisplayInfo()` dioverride secara dinamis oleh subclass pasien.
   - Interface `TerminalCommand` dieksekusi secara polimorfik oleh `CommandProcessor` melalui pemanggilan method `execute(state, args)`.
4. **Encapsulation (Enkapsulasi):** Semua field data pada `Player`, `Patient`, `GameState`, dan `Chapter` berstatus `private` dan hanya dapat diakses melalui method *getter/setter* yang tervalidasi.
5. **Association & Composition:**
   - `Game` HAS-A `Player` (Komposisi).
   - `Game` HAS-A `Terminal` (Komposisi).
   - `Game` HAS-A `GameState` (Komposisi).
   - `Chapter` HAS-MANY `Patient` (Komposisi daftar pasien tiap bab).
6. **Interface:** Interface `TerminalCommand` menjadi kontrak utama arsitektur *Command Pattern*.

---

## 8. Diagram Kelas (UML Class Diagram)

Diagram relasi UML lengkap telah di-generate ke dalam file gambar beresolusi tinggi di `docs/UML_Diagram.png`.

Berikut visualisasi relasi kelas dalam format Mermaid:

```mermaid
classDiagram
    direction TB

    class Character {
        <<abstract>>
        -String name
        -String role
        -String description
        +getName() String
        +getRole() String
        +getDisplayInfo()* String
    }

    class Player {
        -String operatorId
        -int sanity
        -int credits
        -int corruptionLevel
        -boolean hasStabilizerX
        +modifySanity(delta: int)
        +addCredits(amt: int)
        +getDisplayInfo() String
    }

    class Patient {
        <<abstract>>
        -String subjectId
        -int age
        -int lignificationPercentage
        -PatientStatus status
        +getPatientType()* String
        +getDisplayInfo() String
        +setStatus(s: PatientStatus)
    }

    class InfectedPatient {
        -String infectionSource
        +getPatientType() String
    }

    class VIPPatient {
        -int bribeAmount
        -String politicalSponsor
        +getPatientType() String
        +getBribeAmount() int
    }

    class TerminalCommand {
        <<interface>>
        +execute(state, args) CommandResult
        +getCommandName() String
        +getDescription() String
    }

    class Game {
        -Terminal terminal
        -Player player
        -GameState state
        -CommandProcessor commandProcessor
        +initGame(ngPlus: boolean)
        +start() void
    }

    class GameState {
        -int currentChapterIndex
        -boolean newGamePlus
        -Set~EndingType~ completedEndings
        +getCurrentChapter() Chapter
        +triggerEnding(e: Ending)
    }

    class Chapter {
        <<abstract>>
        -int chapterNumber
        -int remainingSerumQuota
        -List~Patient~ patients
        +onChapterStart(state)* void
        +checkChapterCompletion(state)* boolean
        +findPatient(id: String) Patient
    }

    Character <|-- Player
    Character <|-- Patient
    Patient <|-- InfectedPatient
    Patient <|-- VIPPatient
    Game *-- Player : HAS-A
    Game *-- Terminal : HAS-A
    Game *-- GameState : HAS-A
    Game *-- CommandProcessor : HAS-A
    GameState o-- Chapter : HAS-MANY
    Chapter o-- Patient : HAS-MANY
    TerminalCommand <|.. ApproveCommand : implements
    TerminalCommand <|.. LemonCommand : implements
    TerminalCommand <|.. ScanVitalsCommand : implements
```

---

## 9. Cara Menjalankan Game (How to Run)

### Prasyarat Lingkungan
- Pastikan komputer Anda telah terinstal **Java Development Kit (JDK) 17** atau versi yang lebih baru.
- Periksa ketersediaan Java melalui terminal dengan perintah:
  ```bash
  javac -version
  java -version
  ```

### 1. Kompilasi Source Code
Buka terminal (Command Prompt, PowerShell, atau Terminal Linux/macOS) di direktori utama proyek (`d:\Project\PA PPBO game\`), lalu jalankan:

```bash
javac -encoding UTF-8 -d bin -sourcepath src src/Main.java
```

### 2. Jalankan Permainan
Setelah kompilasi berhasil, jalankan game dengan perintah:

```bash
java -Dfile.encoding=UTF-8 -cp bin Main
```

**THE LEMON PROTOCOL // VESPERA-BIOTECH SECTOR 04**  
*Selamat bertugas, Petugas Julian Mercer (#04-K). Ingat protokolnya, jaga kewarasanmu, dan selamatkan Alice.*
