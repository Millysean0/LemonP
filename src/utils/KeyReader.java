package utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Provides instant single-keypress navigation (Arrow keys, WASD, Enter, Space, Tab, Esc, Hotkeys)
 * in Windows interactive consoles without requiring the user to press Enter after every arrow/WASD press.
 * Falls back cleanly to standard line input when running headless/piped.
 */
public class KeyReader {
    private static final String HELPER_CS =
        "using System;\n" +
        "class ReadKeyHelper {\n" +
        "    static int Main() {\n" +
        "        ConsoleKeyInfo k = Console.ReadKey(true);\n" +
        "        if (k.Key == ConsoleKey.UpArrow) return 1001;\n" +
        "        if (k.Key == ConsoleKey.DownArrow) return 1002;\n" +
        "        if (k.Key == ConsoleKey.LeftArrow) return 1003;\n" +
        "        if (k.Key == ConsoleKey.RightArrow) return 1004;\n" +
        "        if (k.Key == ConsoleKey.Enter) return 13;\n" +
        "        if (k.Key == ConsoleKey.Spacebar) return 32;\n" +
        "        if (k.Key == ConsoleKey.Tab) return 9;\n" +
        "        if (k.Key == ConsoleKey.Escape) return 27;\n" +
        "        char ch = char.ToUpperInvariant(k.KeyChar);\n" +
        "        if (ch >= 32 && ch <= 126) return (int)ch;\n" +
        "        return 0;\n" +
        "    }\n" +
        "}\n";

    private static String resolvedHelperPath = null;
    private static boolean helperChecked = false;

    public static boolean isInteractiveConsole() {
        return System.console() != null;
    }

    private static synchronized String getHelperPath() {
        if (helperChecked) {
            return resolvedHelperPath;
        }
        helperChecked = true;

        if (!System.getProperty("os.name").toLowerCase().contains("win")) {
            return null;
        }

        String[] candidates = {
            "bin" + File.separator + "readkey.exe",
            "app" + File.separator + "readkey.exe",
            "readkey.exe",
            "saves" + File.separator + "readkey.exe"
        };
        for (String path : candidates) {
            if (new File(path).exists()) {
                resolvedHelperPath = path;
                return resolvedHelperPath;
            }
        }

        // Auto-compile readkey.exe once using built-in Windows .NET csc.exe if available
        String csc = "C:\\Windows\\Microsoft.NET\\Framework64\\v4.0.30319\\csc.exe";
        if (new File(csc).exists()) {
            try {
                Files.createDirectories(Paths.get("saves"));
                File csFile = new File("saves" + File.separator + "readkey.cs");
                File exeFile = new File("saves" + File.separator + "readkey.exe");
                Files.writeString(csFile.toPath(), HELPER_CS);
                Process p = new ProcessBuilder(csc, "/nologo", "/optimize+", "/out:" + exeFile.getPath(), csFile.getPath())
                    .start();
                int rc = p.waitFor();
                csFile.delete();
                if (rc == 0 && exeFile.exists()) {
                    resolvedHelperPath = exeFile.getPath();
                    return resolvedHelperPath;
                }
            } catch (Exception ignored) {}
        }
        return null;
    }

    /**
     * Reads a single navigation key immediately if running in a Windows interactive console.
     * Returns null if raw single-key mode is unavailable (caller should fall back to Scanner).
     */
    public static String readSingleKey() {
        if (!isInteractiveConsole()) {
            return null;
        }
        String helper = getHelperPath();
        if (helper == null) {
            return null;
        }
        try {
            while (true) {
                Process p = new ProcessBuilder(helper).inheritIO().start();
                int code = p.waitFor();
                if (code == 0) {
                    continue; // Ignore modifier-only keys (Shift/Ctrl/Alt)
                }
                return switch (code) {
                    case 1001 -> "UP";
                    case 1002 -> "DOWN";
                    case 1003 -> "LEFT";
                    case 1004 -> "RIGHT";
                    case 13, 32 -> ""; // Enter or Space executes highlighted item
                    case 9 -> "TAB";
                    case 27 -> "ESC";
                    default -> (code >= 32 && code <= 126) ? String.valueOf((char) code) : "";
                };
            }
        } catch (Exception e) {
            return null;
        }
    }
}
