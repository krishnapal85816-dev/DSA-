
class Solution {
    public String tictactoe(int[][] moves) {

        int[] row = new int[3];
        int[] col = new int[3];

        int diag = 0;
        int antiDiag = 0;

        for (int i = 0; i < moves.length; i++) {

            int r = moves[i][0];
            int c = moves[i][1];

            int val = (i % 2 == 0) ? 1 : -1;

            row[r] += val;
            col[c] += val;

            if (r == c) {
                diag += val;
            }

            if (r + c == 2) {
                antiDiag += val;
            }

            if (Math.abs(row[r]) == 3 ||
                Math.abs(col[c]) == 3 ||
                Math.abs(diag) == 3 ||
                Math.abs(antiDiag) == 3) {

                return val == 1 ? "A" : "B";
            }
        }

        return moves.length == 9 ? "Draw" : "Pending";
    }
}
