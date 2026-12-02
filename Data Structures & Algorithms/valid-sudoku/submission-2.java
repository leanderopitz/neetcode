// Repetition 1
class Solution {
    public boolean isValidSudoku(char[][] board) {
        ArrayList<HashSet<Character>> rows = new ArrayList<>();
        ArrayList<HashSet<Character>> cols = new ArrayList<>();
        ArrayList<HashSet<Character>> grids = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            grids.add(new HashSet<>());
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    continue; 
                }
                if (rows.get(i).contains(board[i][j])) {
                    return false;
                } else {
                    rows.get(i).add(board[i][j]);
                }
                if (cols.get(j).contains(board[i][j])) {
                    return false;
                } else {
                    cols.get(j).add(board[i][j]);
                }
                if (grids.get((i/3) * 3 + (j/3)).contains(board[i][j])) {
                    return false;
                } else {
                    grids.get((i/3) * 3 + (j/3)).add(board[i][j]);
                }
            }
        }
        return true;
    }
}
