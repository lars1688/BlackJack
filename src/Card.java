public class Card {
    String value;
    String type;

    Card(String value, String type) {
        this.value = value;
        this.type = type;
    }

    public String toString() {
        return value + "-" + type;
    }

    public int getValue() {
        if ("A".equals(value)) {
            return 11;
        } else if ("JQK".contains(value)){
            return 10;
        }
        return Integer.parseInt(value);
    }

    public String getImagePath() {
        return "./cards/" + this.toString() + ".png";
    }
}
