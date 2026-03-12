package time;

public class Config {
    public final boolean use24h;
    public final String lang;   // "en" or "de"
    public final boolean dots;

    private Config(boolean use24h, String lang, boolean dots) {
        this.use24h = use24h;
        this.lang = lang;
        this.dots = dots;
    }

    public static Config fromArgs(String[] args) {
        boolean use24h = true;   // default
        String lang = "en";      // default
        boolean dots = true;     // default

        for (String a : args) {
            if (a.equalsIgnoreCase("--12h")) use24h = false;
            if (a.equalsIgnoreCase("--24h")) use24h = true;

            if (a.startsWith("--lang=")) {
                lang = a.substring("--lang=".length()).toLowerCase();
            }

            if (a.equalsIgnoreCase("--dots=on")) dots = true;
            if (a.equalsIgnoreCase("--dots=off")) dots = false;
        }

        return new Config(use24h, lang, dots);
    }
}
