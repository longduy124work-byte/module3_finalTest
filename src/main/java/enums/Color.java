package enums;

public enum Color {

    BLACK("BLACK"),
    BLUE("BLUE"),
    WHITE("WHITE"),
    YELLOW("YELLOW");

    private final String value;

    Color(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }


    public static Color fromDb(String value) {
        return Color.valueOf(value.toUpperCase());
    }
}