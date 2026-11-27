package chapters;

import characters.InfectedPatient;
import characters.Patient;
import core.GameState;

/**
 * Chapter 4: April 2053 — 'Pasar Gelap & Busuk'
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
            "kak... blok apartemen c-14 jebol tadi malam. monster-monster kayu itu masuk lewat tangga darurat.\n\n" +
            "aku sembunyi di ruang bawah tanah tangki air, tapi lenganku tergores kuku salah satu dari mereka...\n" +
            "sekarang darahku warnanya hitam pekat, dan dadaku bunyi krek-krek setiap aku tarik napas.\n" +
            "aku takut kak. aku jalan ke arah gerbang barat benteng kakak sekarang. tunggu aku ya...\n" +
            ">> [CONNECTION LOST — EXTERNAL RELAY TOWER DESTROYED]"
        );

        // Subject #0401 - Viktor Cruz (Advanced Stage, perfect for blacksite transfer or incinerator)
        addPatient(new InfectedPatient(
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
        ));

        // Subject #0402 - Elena Rostova (Essential Technician)
        addPatient(new InfectedPatient(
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
        ));

        addComms("[ENCRYPTED AUDIO // LAB BAWAH TANAH - DR. ARIS VANCE]:\n" +
                 "'Julian, dengarkan aku. Xylo-Serum biasa hanya memperlambat spora, tapi tidak membunuh akarnya.\n" +
                 "Aku hampir menemukan sintesis vaksin permanen dari mutasi spora hidup tahap lanjut!\n" +
                 "Jangan bakar subjek di Bilik 03 dan 04. Kirim mereka lewat jalur lift bawah tanah dengan perintah TRANSFER_BLACKSITE.\n" +
                 "Aku butuh jaringan saraf hidup mereka untuk uji coba terakhir!'");

        addComms("[DARK CHANNEL // VESPER-NULL]:\n" +
                 ">> KAMI MEMBAYAR 8.000 KREDIT PER SUBJEK HIDUP (INFEKSI > 75%).\n" +
                 ">> KAMI JUGA MENJUAL 'STABILIZER-X' SEHARGA 12.000 KREDIT—SATU-SATUNYA OBAT ILEGAL YANG MAMPU\n" +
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
