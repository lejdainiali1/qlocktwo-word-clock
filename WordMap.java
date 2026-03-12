package time;

import java.util.HashMap;
import java.util.Map;

public class WordMap {
	// word -> {row, colStart, length}
    public static final Map<String, int[]> POS = new HashMap<>();

    static {
        // Always words
        POS.put("IT",      new int[]{0, 0, 2});
        POS.put("IS",      new int[]{0, 3, 2});

        // Minute phrases
        POS.put("QUARTER", new int[]{1, 2, 7});
        POS.put("TWENTY",  new int[]{2, 0, 6});
        POS.put("FIVE_M",  new int[]{2, 6, 4});   // FIVE (minutes) in "TWENTYFIVE"
        POS.put("HALF",    new int[]{3, 0, 4});
        POS.put("TEN_M",   new int[]{3, 5, 3});   // TEN (minutes) in row 3

        POS.put("PAST",    new int[]{4, 0, 4});
        POS.put("TO",      new int[]{3, 9, 2});

        POS.put("OCLOCK",  new int[]{9, 5, 5});

        // Hours
        POS.put("ONE",     new int[]{5, 0, 3});
        POS.put("TWO",     new int[]{6, 8, 3});
        POS.put("THREE",   new int[]{5, 6, 5});
        POS.put("FOUR",    new int[]{6, 0, 4});
        POS.put("FIVE_H",  new int[]{6, 4, 4});   // FIVE (hour) in "FOURFIVETWO"
        POS.put("SIX",     new int[]{5, 3, 3});
        POS.put("SEVEN",   new int[]{8, 0, 5});
        POS.put("EIGHT",   new int[]{7, 0, 5});
        POS.put("NINE",    new int[]{4, 7, 4});
        POS.put("TEN_H",   new int[]{9, 0, 3});   // TEN (hour) row 9
        POS.put("ELEVEN",  new int[]{7, 5, 6});
        POS.put("TWELVE",  new int[]{8, 5, 6});
    }

}
