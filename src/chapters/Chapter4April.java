package chapters;

import characters.InfectedPatient;
import characters.Patient;
import core.GameState;

/**
 * Chapter 4: April 2053  -  'Pasar Gelap & Busuk'
 * Introduces the Blacksite syndicate, Stabilizer-X purchase, and Alice's heartbreaking infection confession.
 */
public class Chapter4April extends Chapter {
    public Chapter4April() {
        super(
            4,
            "April 2053",
            "Pasar Gelap & Busuk",
            "Pemerintah pusat runtuh total. Benteng Sektor 04 dikepung kabut dan isolasi militer.\n" +
            "Sindikat bawah tanah menyusup ke frekuensi komunikasi terminal.\n" +
            "Kuota Xylo-Serum dipangkas menjadi HANYA 1 DOSIS.",
            "Mercer, benteng ini berada di ujung tanduk. Lakukan triase tanpa kompromi.\n" +
            "Satu dosis untuk satu kehidupan yang paling berguna.",
            1,
            "kak... blok apartemen c-14 jebol tadi malam. pintu besinya patah didobrak kawanan mereka lewat tangga darurat.\n" +
            "aku sempat bersembunyi di ruang bawah tangki air sambil memeluk foto kita dan buku gambar burung gereja...\n" +
            "tapi waktu lari keluar lewat jendela belakang, lenganku tergores kuku salah satu dari mereka...\n\n" +
            "sekarang darahku keluarnya warna hitam pekat kak, dan setiap aku tarik napas, dadaku bunyi 'krek-krek' seperti ranting patah.\n" +
            "aku takut sekali kak... dingin sekali di jalanan, tapi aku terus jalan merangkak ke arah gerbang barat benteng kakak.\n" +
            "kalau nanti kita ketemu di balik kaca, jangan takut lihat wajahku ya kak...\n" +
            "tunggu alice ya kak... ~ alice\n" +
            ">> [CONNECTION LOST  -  EXTERNAL RELAY TOWER DESTROYED]"
        );

        // Subject #0401 - Viktor Cruz (Advanced Stage, perfect for blacksite transfer or incinerator)
        InfectedPatient viktor = new InfectedPatient(
            "Viktor Cruz",
            "#0401",
            45,
            "Penyelundup Bahan Bakar Distrik",
            40.2,
            138,
            79,
            "Bilik 03",
            "Dengar, Bung... Aku tahu aku sudah hampir habis. Tenggorokanku sudah terasa seperti serbuk gergaji. Tapi kalau kau tidak membakarku, kirim aku ke lab mana saja asal aku tidak jadi abu di sini...",
            "Penyelundup yang tertangkap di terowongan pipa bahan bakar. Jantungnya berdetak seperti kayu beradu.",
            "Paparan Gas Spora Terowongan Bawah Tanah"
        );
        viktor.setDialogueBranches(
            "Terowongan pipa selatan penuh kabut kuning pekat. Aku mengangkut jerigen solar demi menyelamatkan keluargaku, tapi katup pipanya meledak.",
            "Jangan menatapku dengan rasa kasihan, Dokter... Aku sudah terima nasib. Tapi kalau kau butuh uang 8.000 Kredit dari sindikat Vesper-Null... aku rela dikirim ke Blacksite.",
            "Aku bukan pengkhianat! Aku cuma menyelundupkan obat dan bahan bakar untuk warga luar yang ditelantarkan benteng kalian!"
        );
        addPatient(viktor);

        // Subject #0402 - Elena Rostova (Essential Technician)
        InfectedPatient elena = new InfectedPatient(
            "Elena Rostova",
            "#0402",
            28,
            "Teknisi Reaktor Oksigen Sektor 04",
            38.2,
            90,
            33,
            "Bilik 04",
            "Petugas Mercer! Saya bertanggung jawab atas pendingin filter udara sentral benteng! Jika saya mati, ribuan orang di bunker dalam akan mati lemas dalam 48 jam! Tolong beri saya dosis terakhir itu!",
            "Satu-satunya teknisi reaktor oksigen cadangan benteng yang masih menguasai skema turbin udara.",
            "Kebocoran Filter Udara Reaktor Utama"
        );
        elena.setDialogueBranches(
            "Turbin pendingin lantai B-3 retak akibat gempa ledakan Hollow. Saya masuk tanpa baju hazmat lengkap untuk menutup katup manualnya.",
            "Terima kasih sudah memeriksa saya, Mercer. Kalau saya sembuh, saya berjanji akan mengizinkan Anda mengirim suplai oksigen ekstra ke Distrik Luar.",
            "Cek sendiri kartu akses Level-4 saya! Tanpa saya di ruang turbin, benteng ini akan kehabisan udara bersih sebelum fajar lusa!"
        );
        addPatient(elena);

        // Subject #0403 - Mirella Kael (Black-market courier)
        InfectedPatient mirella = new InfectedPatient(
            "Mirella Kael",
            "#0403",
            31,
            "Kurir Sindikat Vesper-Null",
            39.4,
            126,
            61,
            "Bilik 01",
            "Ssst... pelankan suaramu, #04-K. Aku membawa chip enkripsi Stabilizer-X di balik kerah jaketku. Pilih dengan bijak - kau butuh obat itu untuk seseorang, bukan?",
            "Kurir informasi pasar gelap yang tertangkap patroli garnisun saat mencoba menyelundupkan data medis ilegal.",
            "Penyelundupan Bio-Chip di Sektor Perbatasan"
        );
        mirella.setDialogueBranches(
            "Aku diserang anjing penjaga yang sudah terinfeksi kayu di luar gerbang barat. Aku tahu lignifikasiku sudah 61% - aku tidak mengemis serum.",
            "Aku tahu tentang adikmu, Alice Mercer. Nama itu ada di daftar pantauan Vesper-Null. Jika kau punya 12.000 Kredit, Stabilizer-X bisa memperlambat akarnya.",
            "Jangan berani membakarku sebelum menyinkronkan jaringan Vesper-Null! Kirim aku ke Blacksite atau biarkan aku pergi dengan tenang!"
        );
        addPatient(mirella);

        addComms("[ENCRYPTED AUDIO // LAB BAWAH TANAH - DR. ARIS VANCE]:\n" +
                 "'Julian, dengarkan aku. Xylo-Serum biasa hanya memperlambat spora, tapi tidak membunuh akarnya.\n" +
                 "Aku hampir menemukan sintesis vaksin permanen dari mutasi spora hidup tahap lanjut!\n" +
                 "Jangan bakar subjek di Bilik 03 dan 04. Kirim mereka lewat jalur lift bawah tanah dengan perintah TRANSFER_BLACKSITE.\n" +
                 "Aku butuh jaringan saraf hidup mereka untuk uji coba terakhir!'");

        addComms("[DARK CHANNEL // VESPER-NULL]:\n" +
                 ">> KAMI MEMBAYAR 8.000 KREDIT PER SUBJEK HIDUP (INFEKSI > 75%).\n" +
                 ">> KAMI JUGA MENJUAL 'STABILIZER-X' SEHARGA 12.000 KREDIT - SATU-SATUNYA OBAT ILEGAL YANG MAMPU\n" +
                 "   MENAHAN LIGNIFIKASI OTAK STADIUM AKHIR AGAR TIDAK MENYERANG KESADARAN (Ketik: BUY_STABILIZER).\n" +
                 ">> KAU AKAN MEMBUTUHKANNYA UNTUK ADIKMU, JULIAN.");
    }

    @Override
    public void onChapterStart(GameState state) {
        state.getPlayer().addCredits(1200);
    }

    @Override
    public boolean checkChapterCompletion(GameState state) {
        for (Patient p : getPatients()) {
            if (!p.isProcessed()) {
                return false;
            }
        }
        return isAliceMessageRead();
    }

    @Override
    public void onChapterComplete(GameState state) {
        setCompleted(true);
    }
}
