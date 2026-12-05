package utils;

/**
 * Handles terminal aesthetics, ANSI color formatting, and ASCII art displays
 * characteristic of the phosphor green CRT terminal interface.
 */
public class ConsoleFormatter {
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String DIM = "\u001B[2m";

    // Colors
    public static final String GREEN = "\u001B[32m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String RED = "\u001B[31m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String CYAN = "\u001B[36m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String WHITE = "\u001B[37m";
    public static final String GRAY = "\u001B[90m";

    // Backgrounds
    public static final String BG_RED = "\u001B[41m";
    public static final String BG_BLACK = "\u001B[40m";

    private static boolean enableColors = true;

    public static void setEnableColors(boolean enable) {
        enableColors = enable;
    }

    public static String color(String text, String ansiCode) {
        if (!enableColors) return text;
        return ansiCode + text + RESET;
    }

    public static String phosphor(String text) {
        return color(text, BRIGHT_GREEN);
    }

    public static String alert(String text) {
        return color(text, BRIGHT_RED);
    }

    public static String warning(String text) {
        return color(text, BRIGHT_YELLOW);
    }

    public static String system(String text) {
        return color(text, CYAN);
    }

    public static String narrative(String text) {
        return color(text, WHITE);
    }

    public static String faint(String text) {
        return color(text, GRAY);
    }

    /**
     * Plays a crisp terminal scanline transition animation in interactive consoles.
     */
    public static void animateTransition(String label) {
        if (System.console() == null) {
            return;
        }
        try {
            clearScreen();
            String bar = "============================================================";
            System.out.println("\n\n");
            System.out.println(phosphor("   " + bar));
            System.out.print(system("   >> " + label + " "));
            String[] frames = {"[=   ]", "[==  ]", "[=== ]", "[====]"};
            for (String f : frames) {
                System.out.print("\r" + system("   >> " + label + " ") + phosphor(f));
                System.out.flush();
                Thread.sleep(32);
            }
            System.out.println();
            System.out.println(phosphor("   " + bar));
            Thread.sleep(25);
        } catch (InterruptedException ignored) {}
    }

    /**
     * Clears the terminal screen completely.
     * Uses OS native command on Windows ('cls') and ANSI escape sequence on POSIX.
     */
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

    /**
     * Prints text with a subtle pacing effect for immersive storytelling.
     */
    public static void typewrite(String text, int delayMs) {
        if (text == null) return;
        for (char c : text.toCharArray()) {
            System.out.print(c);
            if (delayMs > 0) {
                try {
                    Thread.sleep(delayMs);
                } catch (InterruptedException ignored) {}
            }
        }
        System.out.println();
    }

    public static void pause(java.util.Scanner scanner, String prompt) {
        if (prompt != null && !prompt.isEmpty()) {
            System.out.print(phosphor(prompt));
        }
        if (scanner != null && scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    public static void printDivider(char ch, int length, String ansiColor) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(ch);
        }
        System.out.println(color(sb.toString(), ansiColor));
    }

    public static void printHeader(String title) {
        printDivider('=', 72, GREEN);
        System.out.println(color("  [ " + title + " ]", BRIGHT_GREEN));
        printDivider('=', 72, GREEN);
    }

    public static void printAlertBox(String title, String content) {
        printDivider('!', 72, BRIGHT_RED);
        System.out.println(color("  >>> CRITICAL ALERT: " + title, BRIGHT_RED));
        System.out.println(color("  " + content, RED));
        printDivider('!', 72, BRIGHT_RED);
    }

    public static void printMessageBox(String sender, String message, String color) {
        printDivider('-', 68, color);
        System.out.println(ConsoleFormatter.color("  FROM: " + sender, color));
        printDivider('.', 68, GRAY);
        for (String line : message.split("\n")) {
            System.out.println(ConsoleFormatter.color("  " + line, WHITE));
        }
        printDivider('-', 68, color);
    }

    public static String getBootBanner() {
        return """
        ====================================================================================
         _____ _   _ _____   _     _____ __  __  ___  _   _
        |_   _| | | | ____| | |   | ____|  \\/  |/ _ \\| \\ | |
          | | | |_| |  _|   | |   |  _| | |\\/| | | | |  \\| |
          | | |  _  | |___  | |___| |___| |  | | |_| | |\\  |
          |_| |_| |_|_____| |_____|_____|_|  |_|\\___/|_| \\_|
          ____  ____   ___ _____ ___   ____ ___  _
         |  _ \\|  _ \\ / _ \\_   _/ _ \\ / ___/ _ \\| |
         | |_) | |_) | | | || || | | | |  | | | | |
         |  __/|  _ <| |_| || || |_| | |__| |_| | |___
         |_|   |_| \\_\\\\___/ |_| \\___/ \\____\\___/|_____|
        ------------------------------------------------------------------------------------
         VESPERA-BIOTECH // SECTOR 04 TRIAGE TERMINAL v2.0.53
         "45% LIGNIFIKASI ADALAH BATAS ANTARA MANUSIA DAN KAYU." [CONFIDENTIAL]
        ====================================================================================
        """;
    }

    /**
     * Strips ANSI escape codes to compute true visible character length.
     */
    public static int visibleLength(String text) {
        if (text == null) return 0;
        return text.replaceAll("\u001B\\[[;\\d]*m", "").length();
    }

    /**
     * Pads or truncates a string (which may contain ANSI codes) to exact visible width.
     */
    public static String padRightVisible(String text, int width) {
        if (text == null) text = "";
        int vis = visibleLength(text);
        if (vis == width) {
            return text;
        }
        if (vis > width) {
            StringBuilder out = new StringBuilder();
            int count = 0;
            boolean hasAnsi = false;
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                if (c == '\u001B') {
                    int mIdx = text.indexOf('m', i);
                    if (mIdx != -1) {
                        out.append(text, i, mIdx + 1);
                        hasAnsi = true;
                        i = mIdx;
                        continue;
                    }
                }
                if (count < width) {
                    out.append(c);
                    count++;
                } else {
                    break;
                }
            }
            if (hasAnsi) out.append(RESET);
            return out.toString();
        }
        return text + " ".repeat(width - vis);
    }

    /**
     * Truncates plain text safely to maxWidth.
     */
    public static String truncatePlain(String text, int maxWidth) {
        if (text == null) return "";
        if (text.length() <= maxWidth) return text;
        if (maxWidth <= 3) return text.substring(0, maxWidth);
        return text.substring(0, maxWidth - 3) + "...";
    }
}
