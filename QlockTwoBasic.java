package time;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class QlockTwoBasic {


    public static void main(String[] args) throws InterruptedException {
    	Config cfg = Config.fromArgs(args);
    	Language lang;

    	if (cfg.lang.equals("de")) {
    	    lang = new GermanLanguage();
    	} else {
    	    lang = new EnglishLanguage(); // default
    	}


        while (true) {
            LocalTime now = LocalTime.now();
            String timeLine;
            if (cfg.use24h) {
                timeLine = now.format(DateTimeFormatter.ofPattern("HH:mm"));
            } else {
                timeLine = now.format(DateTimeFormatter.ofPattern("hh:mm"));
            }

            // Phrase in words (rounded to 5-min steps)
            String phrase = lang.phrase(now.getHour(), now.getMinute());

            // Tokens for grid highlighting (Deliverable 3)
            List<String> tokens = TimeToGridWords.tokensFor(now.getHour(), now.getMinute());

            // Build highlight matrix
            boolean[][] on = new boolean[QlockGrid.ROWS][QlockGrid.COLS];
            for (String w : tokens) {
                int[] p = WordMap.POS.get(w);
                if (p != null) {
                    GridHighlighter.mark(on, p[0], p[1], p[2]);
                }
            }

            // Optional minute dots: remainder minutes (0..4)
            int dots = cfg.dots ? (now.getMinute() % 5) : 0;
            clearConsolePortable();
            printHeader();
            System.out.println("IT IS " + timeLine);
            System.out.println(phrase);
            System.out.println();

            // Print grid with dots in the corners (optional feature)
            GridHighlighter.printWithDots(on, dots);

            // Sleep until the next minute boundary
            sleepUntilNextMinute();
        }
        
    }

    // Sleeps until the next exact minute (e.g., 15:30:00)
    private static void sleepUntilNextMinute() throws InterruptedException {
        LocalTime now = LocalTime.now();
        LocalTime next = now.truncatedTo(ChronoUnit.MINUTES).plusMinutes(1);
        long ms = ChronoUnit.MILLIS.between(now, next);
        if (ms < 0) ms = 0;
        Thread.sleep(ms);
    }

    private static void printHeader() {
        System.out.println("QLOCKTWO - Deliverable 5");
        System.out.println("by Ali Lejdaini");
        System.out.println("-----------------------------");
    }

    private static void clearConsolePortable() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("\n".repeat(40));
        }
    }
}
