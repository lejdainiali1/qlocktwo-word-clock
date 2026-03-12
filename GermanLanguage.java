package time;

public class GermanLanguage implements Language {

    private static final String[] H = {
        "NULL", "EINS", "ZWEI", "DREI", "VIER", "FÜNF",
        "SECHS", "SIEBEN", "ACHT", "NEUN", "ZEHN", "ELF", "ZWÖLF"
    };

    @Override
    public String phrase(int hour24, int minute) {
        int r = TimeToWords.round5(minute);
        int h = TimeToWords.hto12(hour24);

        if (r == 0) return "ES IST " + H[h] + " UHR";

        if (r <= 30) {
            return "ES IST " + past(r) + " " + H[h];
        } else {
            int to = 60 - r;
            int next = TimeToWords.nexthourto12(h);
            return "ES IST " + toPhrase(to) + " " + H[next];
        }
    }

    private String past(int r) {
        return switch (r) {
            case 5 -> "FÜNF NACH";
            case 10 -> "ZEHN NACH";
            case 15 -> "VIERTEL NACH";
            case 20 -> "ZWANZIG NACH";
            case 25 -> "FÜNFUNDZWANZIG NACH";
            case 30 -> "HALB NACH";
            default -> "";
        };
    }

    private String toPhrase(int r) {
        return switch (r) {
            case 5 -> "FÜNF VOR";
            case 10 -> "ZEHN VOR";
            case 15 -> "VIERTEL VOR";
            case 20 -> "ZWANZIG VOR";
            case 25 -> "FÜNFUNDZWANZIG VOR";
            default -> "";
        };
    }
}
