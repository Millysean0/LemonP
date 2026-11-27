package utils;

import java.util.Random;

/**
 * Applies visual distortions, glitch effects, and psychological hallucinations
 * based on the player's Sanity stat (0 - 100).
 */
public class SanityEffects {
    private static final Random RANDOM = new Random();
    private static final String[] HALLUCINATIONS = {
        "KAU MEMBAKAR GURU ITU.",
        "KAU MENDENGAR DADA MEREKA BERDERIT?",
        "ALICE MENUNGGUMU DI LUAR KABUT.",
        "RANTING POHON ITU BERDETAK.",
        "APAKAH DARAHMU MASIH MERAH, MERCER?",
        "DIA HANYA KEDINGINAN, JULIAN. BUKAKAN PINTUNYA."
    };

    /**
     * Applies glitch effects to text if sanity is depleted.
     */
    public static String applyGlitch(String text, int sanity) {
        if (sanity >= 75) {
            return text;
        }

        if (sanity <= 0) {
            return ConsoleFormatter.color(">>> DIA HANYA KEDINGINAN, JULIAN. BUKAKAN PINTUNYA. <<<", ConsoleFormatter.BRIGHT_RED);
        }

        // Slight or moderate hallucination
        StringBuilder sb = new StringBuilder();
        double glitchChance = (75.0 - sanity) / 100.0 * 0.15; // 0% to 15% of chars

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetterOrDigit(c) && RANDOM.nextDouble() < glitchChance) {
                char[] glitchChars = {'#', '%', '&', '?', '!', '0', '1', '§', '█'};
                sb.append(glitchChars[RANDOM.nextInt(glitchChars.length)]);
            } else {
                sb.append(c);
            }
        }

        // Insert hallucination text on low sanity
        if (sanity < 35 && RANDOM.nextDouble() < 0.25) {
            String whisper = HALLUCINATIONS[RANDOM.nextInt(HALLUCINATIONS.length)];
            sb.append("\n").append(ConsoleFormatter.color("  [PSYCH-ANOMALY: " + whisper + "]", ConsoleFormatter.RED));
        }

        return sb.toString();
    }

    public static String getMadnessOverride() {
        return ConsoleFormatter.color(
            "\n[CRITICAL ERROR: SYNAPSE COLLAPSE // SANITY = 0%]\n" +
            "SELURUH KONTROL TERMINAL DIBAJAK OLEH SUARA DARI BILIK ISOLASI.\n" +
            "TANGANMU BERGERAK SENDIRI KE PAPAN KETIK...\n" +
            "> INPUT FORCED: OPEN_THE_GATES\n",
            ConsoleFormatter.BRIGHT_RED
        );
    }
}
