class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<List<Character>> set = new HashSet<>();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] != '.') {
                    List<Character> rowSet = new ArrayList<>();
                    List<Character> colSet = new ArrayList<>();
                    List<Character> squareSet = new ArrayList<>();

                    rowSet.add((char) i);
                    rowSet.add(board[i][j]);
                    colSet.add(board[i][j]);
                    colSet.add((char) j);
                    squareSet.add((char) (i / 3));
                    squareSet.add((char) (j / 3));
                    squareSet.add(board[i][j]);

                    if (set.contains(rowSet) || set.contains(colSet) || set.contains(squareSet)) {
                        return false;
                    }

                    set.add(rowSet);
                    set.add(colSet);
                    set.add(squareSet);
                }
            }
        }

        return true;
    }
}
