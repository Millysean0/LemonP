package chapters;

import characters.InfectedPatient;
import characters.Patient;
import characters.VIPPatient;
import core.GameState;

/**
 * Chapter 2: Februari 2053 — 'Harga Sebuah Nyawa'
 * The pivotal moral bribe dilemma: Corrupt Elite vs. Selfless School Teacher.
 */
public class Chapter2February extends Chapter {
    public Chapter2February() {
        super(
            2,
            "Februari 2053",
            "Harga Sebuah Nyawa",
            "Inflasi melumpuhkan ekonomi perkotaan. Harga filter udara HEPA-9 di Distrik Luar melonjak\n" +
            "hingga 2.500 Kredit, sementara gaji bulanan Julian tetap 1.200 Kredit.\n" +
            "Kuota Xylo-Serum dipangkas menjadi 2 Dosis.",
            "Efisiensi adalah kata kunci bulan ini. Kuota serum dipangkas.\n" +
            "Berikan hanya kepada yang memiliki nilai strategis bagi stabilitas benteng.",
            2,
            "" // Dynamically set based on player's moral choice
        );

        // VIP Damian Kerr (64% Lignification, offers 5000 CR bribe + threat)
        addPatient(new VIPPatient(
            "Damian Vance-Kerr",
            "#0211",
            21,
            "Bangsawan Industri / Keponakan Wk. Gubernur",
            39.8,
            135,
            64,
            "Bilik 01",
            "Hei! Babon di balik kaca! Paman saya sudah bayar kalian semua! Cepat suntikkan obat itu! Leherku terasa kaku, sialan—kalau aku keluar dari sini, aku pastikan keluargamu membusuk di selokan!",
            "Tertular saat pesta ilegal di bunker steril Distrik Dalam. Mengandalkan koneksi politik pamannya.",
            5000,
            "Wakil Gubernur Kerr",
            "Aku tahu di mana adikmu tinggal. Satu telepon dariku, jatah makanannya dihapus!"
        ));

        // Sarah Jenkins (12% Lignification, innocent teacher)
        addPatient(new InfectedPatient(
            "Ibu Sarah Jenkins",
            "#0212",
            34,
            "Guru Sekolah Dasar Distrik Luar",
            37.4,
            78,
            12,
            "Bilik 02",
            "Petugas... saya tidak apa-apa jika jatah obat saya diberikan kepada anak-anak dulu. Tapi pemuda di sebelah saya... matanya sudah tidak berkedip sama sekali. Tolong, kalau memang tidak ada obat untuk saya, setidaknya jangan biarkan dia keluar dari bilik itu. Dan tolong sampaikan pada murid-murid saya di Kelas 3B untuk tetap memakai masker mereka...",
            "Guru SD berdedikasi. Memberikan masker cadangan miliknya kepada seorang murid yang sesak napas saat kebocoran pipa ventilasi.",
            "Pengorbanan Masker di Kelas Sekolah"
        ));

        addComms("[ENCRYPTED CH-09 // WAKIL GUBERNUR KERR]:\n" +
                 "'Petugas #04-K. Kami tahu adikmu tinggal di Blok C-14 Distrik Luar. Kami juga tahu filter udaranya akan kedaluwarsa minggu ini.\n" +
                 "Berikan serum terakhir itu pada keponakanku di Bilik 01, dan musnahkan wanita di Bilik 02.\n" +
                 "5.000 Kredit akan langsung ditransfer ke akun pribadimu detik ini juga. Pikirkan adikmu, bukan orang asing.'");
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

        // Dynamically adjust Alice's message based on player's choice
        if (state.isDamianBribed()) {
            setAliceMessage(
                "Kak Julian! Filter udara kelas medis kiriman kakak sudah sampai kemarin sore!\n" +
                "Mesinnya canggih banget, udara kamarku jadi segar dan tidak ada bau belerang kuning lagi.\n" +
                "Kakak dapat uang dari mana beli filter semahal itu? Alice bangga sekali sama Kakak...\n" +
                "Jaga kesehatan ya Kak."
            );
        } else {
            setAliceMessage(
                "Kak, maaf baru balas. Mesin filter udaranya mati kemarin malam karena filternya gosong.\n" +
                "Debu kuningnya masuk lewat celah jendela... aku batuk-batuk terus dari pagi, tenggorokanku\n" +
                "rasanya gatal banget seperti ada pasir yang mengering.\n" +
                "Tapi tenang aja kak, aku minum air hangat terus kok. Kakak jangan khawatir ya..."
            );
        }

        return isAliceMessageRead();
    }

    @Override
    public void onChapterComplete(GameState state) {
        setCompleted(true);
    }
}
