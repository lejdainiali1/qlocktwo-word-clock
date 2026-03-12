package time;

import java.util.ArrayList;
import java.util.List;

public class TimeToGridWords {

    public static List<String> tokensFor(int hour24, int minute) {
        List<String> t = new ArrayList<>();
        t.add("IT");
        t.add("IS");

        int rounded = TimeToWords.round5(minute);
        int hour12 = TimeToWords.hto12(hour24);

        if (rounded == 0) {
            t.add(hourToken(hour12));
            t.add("OCLOCK");
            return t;
        }

        if (rounded <= 30) {
            addMinuteTokensPast(t, rounded);
            t.add("PAST");
            t.add(hourToken(hour12));
            return t;
        } else {
            int to = 60 - rounded;
            int next = TimeToWords.nexthourto12(hour12);
            addMinuteTokensTo(t, to);
            t.add("TO");
            t.add(hourToken(next));
            return t;
        }
    }

    private static void addMinuteTokensPast(List<String> t, int rounded) {
        switch (rounded) {
            case 5:  t.add("FIVE_M"); break;
            case 10: t.add("TEN_M"); break;
            case 15: t.add("QUARTER"); break;
            case 20: t.add("TWENTY"); break;
            case 25: t.add("TWENTY"); t.add("FIVE_M"); break;
            case 30: t.add("HALF"); break;
        }
    }

    private static void addMinuteTokensTo(List<String> t, int to) {
        switch (to) {
            case 5:  t.add("FIVE_M"); break;
            case 10: t.add("TEN_M"); break;
            case 15: t.add("QUARTER"); break;
            case 20: t.add("TWENTY"); break;
            case 25: t.add("TWENTY"); t.add("FIVE_M"); break;
        }
    }

    private static String hourToken(int hour12) {
        switch (hour12) {
            case 1: return "ONE";
            case 2: return "TWO";
            case 3: return "THREE";
            case 4: return "FOUR";
            case 5: return "FIVE_H";
            case 6: return "SIX";
            case 7: return "SEVEN";
            case 8: return "EIGHT";
            case 9: return "NINE";
            case 10:return "TEN_H";
            case 11:return "ELEVEN";
            case 12:return "TWELVE";
        }
        throw new IllegalArgumentException("hour out of range");
    }
}
