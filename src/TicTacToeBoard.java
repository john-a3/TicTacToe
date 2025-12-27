public class TicTacToeBoard {

    public static final int X = 1;
    public static final int O = -1;
    public static final int EMPTY = 0;

    public int[] board;

    public TicTacToeBoard() {
        board = new int[9];

        for (int i = 0; i < 9; i++) {
            board[i] = EMPTY;
        }
    }

    public TicTacToeBoard(int[] board) {
        this.board = new int[9];
        System.arraycopy(board, 0, this.board, 0, 9);
    }

    public int getPosition(int position) {
        return board[position - 1];
    }

    public void setPosition(int position, int value) {
        board[position - 1] = value;
    }

    public int winner() {
        //horizontal
        if (board[0] != 0 && board[0] == board[1] && board[0] == board[2]) {
            return board[0];
        }
        else if (board[3] != 0 && board[3] == board[4] && board[3] == board[5]) {
            return board[3];
        }
        else if (board[6] != 0 && board[6] == board[7] && board[6] == board[8]) {
            return board[6];
        }
        //vertical
        else if (board[0] != 0 && board[0] == board[3] && board[0] == board[6]) {
            return board[0];
        }
        else if (board[1] != 0 && board[1] == board[4] && board[1] == board[7]) {
            return board[1];
        }
        else if (board[2] != 0 && board[2] == board[5] && board[2] == board[8]) {
            return board[2];
        }
        //diagnal
        else if (board[0] != 0 && board[0] == board[4] && board[0] == board[8]) {
            return board[0];
        }
        else if (board[2] != 0 && board[2] == board[4] && board[2] == board[6]) {
            return board[2];
        }
        else {return EMPTY;}
    }

    public boolean tie() {
        if (winner() == 0) {
            for (int i = 0; i < 9; i++) {
                if (board[i] == 0) {
                    return false;
                }
            }
        }
        else {
            return false;
        }
        return true;
    }

    public void print() {
        for (int i = 1; i < 10; i++) {
            if (i == 9) {
                if (board[i - 1] == EMPTY) {
                    System.out.print("\n");
                }
                else if (board[i - 1] == X) {
                    System.out.print("X\n");
                }
                else if (board[i - 1] == O) {
                    System.out.print("O\n");
                }
            }
            else if (i == 2 || i == 5 || i == 8) {
                if (board[i - 1] == EMPTY) {
                    System.out.print("| |");
                }
                else if (board[i - 1] == X) {
                    System.out.print("|X|");
                }
                else if (board[i - 1] == O) {
                    System.out.print("|O|");
                }
            }
            else if (i % 3 == 0) {
                if (board[i - 1] == EMPTY) {
                    System.out.print("\n");
                    System.out.println("-+-+-");
                }
                else if (board[i - 1] == X) {
                    System.out.print("X\n");
                    System.out.println("-+-+-");
                }
                else if (board[i - 1] == O) {
                    System.out.print("O\n");
                    System.out.println("-+-+-");
                }
            }
            else {
                if (board[i - 1] == EMPTY) {
                    System.out.print(" ");
                }
                else if (board[i - 1] == X) {
                    System.out.print("X");
                }
                else if (board[i - 1] == O) {
                    System.out.print("O");
                }
            }
        }
    }

    public TicTacToeBoard copy() {
        return new TicTacToeBoard(board);
    }
}
