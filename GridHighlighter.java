package time;

public class GridHighlighter {

    public static void mark(boolean[][] on, int row, int col, int length) {
        for (int c = col; c < col + length; c++) {
            on[row][c] = true;
        }
    }

    // Optional dots feature: show 1..4 dots at the corners (outside the grid)
    public static void printWithDots(boolean[][] on, int dots) {
        boolean tl = dots >= 1; // top-left
        boolean tr = dots >= 2; // top-right
        boolean bl = dots >= 3; // bottom-left
        boolean br = dots >= 4; // bottom-right

        for (int r = 0; r < QlockGrid.ROWS; r++) {
            boolean leftDot  = (r == 0) ? tl : (r == QlockGrid.ROWS - 1) ? bl : false;
            boolean rightDot = (r == 0) ? tr : (r == QlockGrid.ROWS - 1) ? br : false;

            System.out.print(leftDot ? "• " : "  ");

            for (int c = 0; c < QlockGrid.COLS; c++) {
                char ch = QlockGrid.GRID[r].charAt(c);
                System.out.print(on[r][c] ? Character.toUpperCase(ch) : Character.toLowerCase(ch));
            }

            System.out.println(rightDot ? " •" : "  ");
        }
    }
}
