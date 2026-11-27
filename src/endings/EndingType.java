package endings;

/**
 * Enumeration of the 6 distinct endings in The Lemon Protocol.
 */
public enum EndingType {
    TRUE_ENDING_FIRST_SPRING(0, "The First Spring", "Musim Semi Pertama (True Ending / NG+)"),
    ENDING_1_ASHES_OF_SALVATION(1, "Ashes of Salvation", "Pengorbanan Demi Kemanusiaan"),
    ENDING_2_THE_HALF_HOLLOW(2, "The Half-Hollow", "Perjudian yang Berhasil Sebagian"),
    ENDING_3_THE_WOODEN_EMBRACE(3, "The Wooden Embrace", "Kegagalan Serum & Cinta yang Buta"),
    ENDING_4_SUBJECT_A01(4, "Subject A-01", "Pengkhianatan Tertinggi"),
    ENDING_5_OPEN_THE_GATES(5, "Open the Gates", "Jalur Kegilaan Total");

    private final int id;
    private final String title;
    private final String subtitle;

    EndingType(int id, String title, String subtitle) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }
}
