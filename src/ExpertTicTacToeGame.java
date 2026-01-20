public class ExpertTicTacToeGame extends TicTacToeGame {
    
    private int evaluateMove(TicTacToeBoard board, int player, int position) {
        TicTacToeBoard copy = board.copy();
        copy.setPosition(position, player);

        if (copy.winner() == player) {
            return 1;
        }
        else if (copy.winner() == -(player)) {
            return -1;
        }
        else if (copy.tie()) {
            return 0;
        }
        else {
            int moveValue = 1;
            for (int i = 0; i < 9; i++) {
                if (copy.getPosition(i+1) == 0) { // if the position is empty
                    TicTacToeBoard newBoard = copy.copy();
                    int result = -(evaluateMove(newBoard, -player, i+1));
                    if (moveValue > result){
                        moveValue = result;
                    } 
                }
            }
            return moveValue;
        }
    }

    @Override
    public int bestMoveByPlayer(TicTacToeBoard board, int player) {
        // maybe use a hash map
        int lastTie = -1;
        for (int i = 0; i < 9; i++) {
            if (board.getPosition(i+1) == 0) {
                int result = evaluateMove(board, player, i+1);
                //System.out.println(result);

                if (result == 1) {
                    return i+1;
                }
                else if (result == 0) {
                    lastTie = i+1;
                }
            }
        }

        if (lastTie != -1) {
            return lastTie;
        }
        else {
            for (int i = 0; i < 9; i++) {
                if (board.getPosition(i+1) == 0) {
                    return i+1;
                }
            }
        }
        return -1;
    } 
}
