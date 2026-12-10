# THE LEMON PROTOCOL

> **Dystopian Medical Ethics Triage Simulator & Interactive Console Novel**  
> **Project Pemrograman Berorientasi Objek (PPBO)** | **Java 17+ (CLI & Windows `.exe`)**  
> **Durasi:** ±30–45 Menit | **Ending:** 6 Cabang + *New Game+*

---

## 1. Sinopsis Singkat

Tahun 2053. Wabah spora parasit **Timber Heart** mengubah jantung dan saraf manusia menjadi serat kayu keras (*The Hollow*). Kamu berperan sebagai **Julian Mercer (#04-K)**, petugas triase medis di **Benteng Sektor 04**, yang bekerja demi mengirim filter udara untuk adiknya, **Alice Mercer**, di Distrik Luar.

Di balik kaca bilik isolasi, angka **45% infeksi kayu** menjadi batas mutlak:
- **$\le 45\%$**: Masih bisa diselamatkan dengan **Xylo-Serum** (kuota terbatas).
- **$> 45\%$**: Wajib dimusnahkan dengan insinerator plasma **1.200°C** (**Protokol Lemon**).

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

### Aturan & Tips Penting Gameplay
1. **Wajib Periksa Sebelum Memutuskan:** Tombol **Suntik (`[E]`)** dan **Bakar (`[L]`)** hanya muncul setelah kamu mengecek kondisi (`[V]`) dan membaca berkas (`[I]`) pasien.
2. **Waspadai Data Palsu (`[PRA-ISI]`):** Beberapa pasien hadir dengan data vital dan berkas yang sudah terisi angka aman palsu, serta pasien non-inti diacak setiap *run*. Gunakan **`[O] Ajak Ngobrol` $\to$ `[3] Interogasi keras`** untuk membongkar kebohongan dan melihat % infeksi aslinya.
3. **Jaga Sanity & Moralitas:** Setiap pilihan dialog, menyelamatkan warga, membakar pasien sehat, menerima suap, atau mengirim subjek ke lab (`T`) memengaruhi **Sanity Meter** dan **Morality**. Jika Sanity menyentuh `0%`, permainan berakhir tragis (*Ending 5*).
4. **Progres Otomatis:** Setelah seluruh pasien di chapter selesai ditangani (dan surat Alice dibaca), permainan otomatis berlanjut ke bulan berikutnya.

---

## 3. Alur Bab & Ending

- **Chapter 0 (Prolog — Des 2052):** Wawancara dengan Direktur Marcus Thorne & simulasi triase pada **Marcus Boyd (`#0001`)**.
- **Chapter 1–4 (Jan–Apr 2053):** Pengetatan kuota serum, dilema suap **Damian Kerr vs Ibu Sarah**, krisis **Sayap Timur**, dan kemunculan pasar gelap **Vesper-Null** (jual subjek `+8.000 CR`, beli obat penahan `12.000 CR`).
- **Chapter 5 (Mei 2053):** Klimaks moral menentukan 1 dari **6 Ending** (*True Ending: The First Spring*, *Ashes of Salvation*, *The Half-Hollow*, *The Wooden Embrace*, *Subject A-01*, *Open the Gates*).
- **New Game+:** Terbuka otomatis setelah menamatkan **Ending 1** dan **Ending 2**.

---

## 4. Arsitektur OOP & Diagram Kelas (UML)

Proyek ini menerapkan seluruh pilar OOP sesuai spesifikasi tugas:
- **Abstraction & Inheritance:** `Character` $\to$ `Player`, `Patient`, `NPC`; `Patient` $\to$ `InfectedPatient`, `VIPPatient`; `Chapter` $\to$ `Chapter0Prologue` s/d `Chapter5May`.
- **Polymorphism & Interface:** `TerminalCommand` diimplementasikan oleh seluruh command (`ApproveCommand`, `LemonCommand`, `MonitorCellCommand`, `ScanVitalsCommand`, `SaveCommand`, dll.) dan dieksekusi polimorfik oleh `CommandProcessor`.
- **Encapsulation:** Seluruh atribut entity bersifat `private` dengan validasi pada *getter/setter*.
- **Association & Composition:** `Game` memiliki `Player`, `Terminal`, `GameState`, `CommandProcessor`, dan `ActionPanel`; `Chapter` memiliki `List<Patient>`.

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
        +readNavKey() String
        +hasRawNav() boolean
        +displayEnding(e: Ending, p: Player) void
    }

    class ActionPanel {
        -int focusedPatientIndex
        -int selectedActionIndex
        -boolean talkMode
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
        +processInput(state: GameState, raw: String) CommandResult
    }

    class Character {
        <<abstract>>
        -String name
        -String role
        +getDisplayInfo()* String
    }

    class Player {
        -String operatorId
        -int sanity
        -int morality
        -int credits
        +modifySanity(delta: int) void
        +modifyMorality(delta: int) void
    }

    class Patient {
        <<abstract>>
        -String subjectId
        -int lignificationPercentage
        -boolean hasFakeRecords
        -PatientStatus status
        +getPatientType()* String
        +getAsciiPortrait() String[]
        +revealFakeRecords() boolean
    }

    class InfectedPatient {
        -String infectionSource
        +getPatientType() String
    }

    class VIPPatient {
        -int bribeAmount
        -String politicalSponsor
        +getPatientType() String
    }

    class Chapter {
        <<abstract>>
        -int chapterNumber
        -int remainingSerumQuota
        -List~Patient~ patients
        +onChapterStart(state: GameState)* void
        +checkChapterCompletion(state: GameState)* boolean
    }

    class TerminalCommand {
        <<interface>>
        +execute(state: GameState, args: String[]) CommandResult
        +getCommandName() String
    }

    Game *-- Player
    Game *-- Terminal
    Game *-- GameState
    Game *-- CommandProcessor
    Game *-- ActionPanel
    ActionPanel *-- NotesMenu
    GameState o-- Chapter
    Chapter o-- Patient
    CommandProcessor o-- TerminalCommand
    Character <|-- Player
    Character <|-- Patient
    Patient <|-- InfectedPatient
    Patient <|-- VIPPatient
    TerminalCommand <|.. ApproveCommand
    TerminalCommand <|.. LemonCommand
    TerminalCommand <|.. MonitorCellCommand
    TerminalCommand <|.. ScanVitalsCommand
```

---

## 5. Cara Menjalankan

### Opsi A: Windows Executable (`.exe`)
1. Unduh **`TheLemonProtocol-Windows-x64.zip`** dari halaman **Releases**.
2. Ekstrak folder, lalu jalankan **`TheLemonProtocol.exe`**.

### Opsi B: Terminal / PowerShell (Java JDK 17+)
1. **Kompilasi:**
   ```powershell
   javac --release 17 -encoding UTF-8 -d bin -sourcepath src (Get-ChildItem -Path src -Recurse -Filter "*.java").FullName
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
