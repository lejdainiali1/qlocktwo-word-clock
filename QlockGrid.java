package time;

public class QlockGrid {
	// 10 rows, 11 columns (based on the provided example grid)
    public static final String[] GRID = {
        "ITLISASAMPM",
        "ACQUARTERDC",
        "TWENTYFIVEX",
        "HALFSTENFTO",
        "PASTERUNINE",
        "ONESIXTHREE",
        "FOURFIVETWO",
        "EIGHTELEVEN",
        "SEVENTWELVE",
        "TENSEOCLOCK"   // using OCLOCK without apostrophe for matching
    };

    public static final int ROWS = GRID.length;
    public static final int COLS = GRID[0].length();

}
