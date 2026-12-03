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

- **Antarmuka Pos Pemeriksaan 4-Zona (*That's Not My Neighbor* Style):**
  - **Kiri Pojok:** Jendela observasi karakter ASCII dinamis yang berubah sesuai kondisi pasien (normal, tertekan, hingga bermutasi Hollow) beserta ID & status bilik.
  - **Sebelah Karakter:** Kotak obrolan interkom langsung yang merekam percakapan Julian dengan pasien secara real-time.
  - **Tengah:** Panel Detail Informasi berisi profil pasien, hasil pemindaian biometrik, berkas riwayat sosial, dan **Log Sistem & Aktivitas Terbaru**.
  - **Ujung Kanan:** Menu Tindakan interaktif yang dapat digerakkan dengan **Arrow Keys / WASD + Enter**.
- **Menu Start & Judul *THE LEMON PROTOCOL*:** Layar awal kini menampilkan banner judul *THE LEMON PROTOCOL*, informasi status save aktif, dan menu navigasi yang bersih.
- **Sanity Meter & Sistem Moralitas:**
  - **Morality (`-100` s/d `+100`):** Dipengaruhi oleh pilihan wawancara prolog, topik obrolan interkom (empati vs interogasi keras), penyelamatan pasien, penerimaan suap, dan penjualan subjek ke Blacksite.
  - **Sanity Meter (`0%` s/d `100%`):** Terhubung langsung dengan moralitas dan tindakan pemain. Saat Sanity menurun, teks terminal mengalami distorsi glitch dan halusinasi psikologis. Nilai Sanity & Moralitas menjadi syarat penentu untuk meraih *True Ending* dan *Ending 2*, serta memicu *Ending 5* jika menyentuh 0%.
- **Obrolan Interaktif Berdampak Moral:** Memilih **Obrol / Interkom (`[O]`)** kini membuka pilihan dialog bercabang dengan setiap pasien (tanya kronologi, tenangkan dengan empati, atau desak/interogasi).
- **Prolog Naratif & Tutorial (Chapter 0: Desember 2052):** Mengisahkan Julian melamar posisi Petugas Triase #04-K demi membeli Filter HEPA-9 untuk adiknya, Alice, diikuti wawancara moral dengan Direktur Marcus Thorne dan simulasi triase pada Subjek Uji #0001 (Marcus Boyd).
- **Surat Alice yang Emosional:** Surat dan pesan P2P dari Alice di setiap chapter ditulis lebih mendalam untuk menggambarkan ikatan kakak-adik di tengah wabah *Timber Heart*.
- **Save & Load Game:** Simpan kemajuan kapan saja menggunakan menu **Simpan Game (`[G]`)** atau perintah `SAVE`, lalu lanjutkan langsung dari Menu Utama.
- **Meta-Narrative New Game+ (NG+):** Disembunyikan dari menu hingga pemain menamatkan Ending 1 (*Ashes of Salvation*) dan Ending 2 (*The Half-Hollow*).

---

## 4. Panduan Kontrol & Navigasi

| Tombol / Hotkey | Fungsi | Keterangan |
|---|---|---|
| `[W]` / `[S]` atau `[Panah Atas / Bawah]` | Navigasi Menu | Menggerakkan kursor `[>]` pada Menu Tindakan di ujung kanan. |
| `[A]` / `[D]` atau `[Panah Kiri / Kanan]` / `[Tab]` | Ganti Bilik Pasien | Berpindah antar bilik isolasi (Bilik 01, 02, dst.). |
| `[Enter]` | Eksekusi Pilihan | Menjalankan tindakan yang sedang disorot oleh kursor `[>]`. |
| `[V]` | Cek Biometrik | Memindai suhu tubuh, detak jantung, dan % lignifikasi pasien. |
| `[I]` | Buka Berkas (Inspect) | Membuka riwayat sosial dan latar belakang pasien. |
| `[O]` | Obrol / Interkom | Membuka dialog interaktif 3 cabang dengan pasien di bilik aktif. |
| `[E]` | Suntik Serum (Approve) | Menyuntikkan 1 dosis Xylo-Serum (rekomendasi jika $\le 45\%$). |
| `[L]` | Bakar Plasma (LEMON) | Mengaktifkan insinerator 1.200°C (rekomendasi jika $> 45\%$). |
| `[T]` | Transfer Blacksite | *(Chapter 4+)* Mengirim subjek ke sindikat Vesper-Null (`+8.000 CR`, `-25 Moral`, `-15 Sanity`). |
| `[B]` | Beli Stabilizer-X | *(Chapter 4+)* Membeli ampul *Stabilizer-X* (`12.000 CR`, `-10 Moral`). |
| `[K]` | Cek Transmisi Garnisun | Membuka pesan militer, memo Thorne, dan saluran rahasia. |
| `[P]` | Baca Surat Alice | Membuka terminal P2P pribadi untuk membaca surat dari Alice. |
| `[N]` / `[C]` | Menu Catatan & Arsip | Membuka arsip rekam medis, surat Alice, intel, dan manual patologi. |
| `[G]` | Simpan Game (Save) | Menyimpan progres aktif ke slot penyimpanan. |
| `[X]` | Lanjut Bulan Berikutnya | Menyelesaikan triase bulan berjalan dan berpindah ke chapter selanjutnya. |

### Perintah Eksklusif New Game+ (NG+)
| Tombol / Perintah | Target Chapter | Fungsi & Efek |
|---|---|---|
| `[Q]` / `WARN_EVAC [C-14]` | Chapter 3 | Peringatkan Alice di Blok C-14 agar segera mengungsi sebelum serbuan Hollow (menekan lignifikasi Alice ke 28%). |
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

    class Game {
        -Terminal terminal
        -Player player
        -GameState state
        -CommandProcessor commandProcessor
        -ActionPanel actionPanel
        +initGame(ngPlus: boolean, loadSave: boolean)
        +start() void
    }

    class GameState {
        -int currentChapterIndex
        -boolean newGamePlus
        -Set~EndingType~ completedEndings
        -List~String~ systemLogs
        +getCurrentChapter() Chapter
        +log(entry: String) void
        +triggerEnding(e: Ending) void
    }

    class Terminal {
        -Scanner scanner
        +displayBootSequence(p: Player, ng: boolean)
        +displayChapterIntro(c: Chapter, p: Player)
        +displayEnding(e: Ending, p: Player)
        +readInput() String
    }

    class ActionPanel {
        -int focusedPatientIndex
        -int selectedActionIndex
        -NotesMenu notesMenu
        +displayPanel(state: GameState) void
        +resolveCommand(state: GameState, input: String) String
    }

    class NotesMenu {
        -Terminal terminal
        -GameState state
        +openMenu() void
    }

    class CommandProcessor {
        -Map~String, TerminalCommand~ commandRegistry
        +registerCommand(cmd: TerminalCommand) void
        +processInput(state: GameState, raw: String) CommandResult
    }

    class SaveManager {
        +saveActiveGame(state: GameState)$ boolean
        +loadActiveGame(state: GameState)$ boolean
        +saveGame(endings: Set, ngPlus: boolean)$ void
        +isNgPlusEligible()$ boolean
    }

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
        -int morality
        -int credits
        -boolean hasStabilizerX
        +modifySanity(delta: int) void
        +modifyMorality(delta: int) void
        +addCredits(amt: int) void
        +getDisplayInfo() String
    }

    class Patient {
        <<abstract>>
        -String subjectId
        -int age
        -int lignificationPercentage
        -PatientStatus status
        -List~String~ chatHistory
        +getPatientType()* String
        +getAsciiPortrait() String[]
        +addChat(speaker: String, msg: String) void
        +setStatus(s: PatientStatus) void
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

    class NPC {
        -String faction
        +getDisplayInfo() String
    }

    class Chapter {
        <<abstract>>
        -int chapterNumber
        -String monthYear
        -int remainingSerumQuota
        -List~Patient~ patients
        +onChapterStart(state: GameState)* void
        +checkChapterCompletion(state: GameState)* boolean
        +findPatient(id: String) Patient
    }

    class Chapter0Prologue {
        +playPrologueInterview(t: Terminal, p: Player) void
    }

    class TerminalCommand {
        <<interface>>
        +execute(state: GameState, args: String[]) CommandResult
        +getCommandName() String
        +getDescription() String
    }

    class ApproveCommand {
        +execute(state: GameState, args: String[]) CommandResult
    }
    class LemonCommand {
        +execute(state: GameState, args: String[]) CommandResult
    }
    class MonitorCellCommand {
        +execute(state: GameState, args: String[]) CommandResult
    }
    class ScanVitalsCommand {
        +execute(state: GameState, args: String[]) CommandResult
    }
    class SaveCommand {
        +execute(state: GameState, args: String[]) CommandResult
    }

    Game *-- Player : HAS-A
    Game *-- Terminal : HAS-A
    Game *-- GameState : HAS-A
    Game *-- CommandProcessor : HAS-A
    Game *-- ActionPanel : HAS-A
    ActionPanel *-- NotesMenu : HAS-A
    GameState o-- Chapter : HAS-MANY
    Chapter o-- Patient : HAS-MANY
    CommandProcessor o-- TerminalCommand : dispatches
    Game ..> SaveManager : persists

    Character <|-- Player
    Character <|-- Patient
    Character <|-- NPC
    Patient <|-- InfectedPatient
    Patient <|-- VIPPatient
    Chapter <|-- Chapter0Prologue

    TerminalCommand <|.. ApproveCommand
    TerminalCommand <|.. LemonCommand
    TerminalCommand <|.. MonitorCellCommand
    TerminalCommand <|.. ScanVitalsCommand
    TerminalCommand <|.. SaveCommand
```

---

## 9. Cara Menjalankan Game (How to Run)

### Opsi A: Versi Windows Executable (`.exe`) — Tanpa Perlu Instal Java
1. Buka halaman **Releases** pada repositori GitHub ini.
2. Unduh file **`TheLemonProtocol-Windows-x64.zip`**.
3. Ekstrak seluruh isi file `.zip` ke sebuah folder, lalu klik dua kali **`TheLemonProtocol.exe`** untuk langsung bermain di jendela terminal Windows.

### Opsi B: Versi Terminal / CMD (Source Code Java 17+)
#### Prasyarat Lingkungan
- Pastikan komputer Anda telah terinstal **Java Development Kit (JDK) 17** atau versi yang lebih baru (`javac -version`, `java -version`).

#### 1. Kompilasi Source Code
Buka terminal (Command Prompt / PowerShell / Terminal) di direktori utama proyek, lalu jalankan:
```powershell
javac --release 17 -encoding UTF-8 -d bin -sourcepath src (Get-ChildItem -Path src -Recurse -Filter "*.java").FullName
```
*(Atau di CMD / Linux/macOS: `javac -encoding UTF-8 -d bin -sourcepath src src/Main.java`)*

#### 2. Jalankan Permainan
**PowerShell (Windows):**
```powershell
java "-Dfile.encoding=UTF-8" -cp bin Main
```
**CMD / Linux / macOS:**
```bash
java -Dfile.encoding=UTF-8 -cp bin Main
```

---

**THE LEMON PROTOCOL // VESPERA-BIOTECH SECTOR 04**  
*Selamat bertugas, Petugas Julian Mercer (#04-K). Ingat protokolnya, jaga kewarasanmu, dan selamatkan Alice.*
