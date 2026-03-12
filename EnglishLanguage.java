package time;

public class EnglishLanguage implements Language {
    @Override
    public String phrase(int hour24, int minute) {
        return TimeToWords.wordsFor(hour24, minute);
    }
}
