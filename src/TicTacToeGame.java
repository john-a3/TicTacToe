
import java.util.Scanner;

public class TicTacToeGame {

    private int human;
    private int computer;

    public int getPositionFromUser(TicTacToeBoard board, String prompt) {
        Scanner input = new Scanner(System.in);

        board.print();

        System.out.println(prompt);
        String position = input.next();

        while (position.length() != 1) {
            board.print();
            System.out.println(prompt);
            position = input.next();
        }
        
        int pos = convert(position);

        while (board.getPosition(pos) != 0) {
            board.print();
            System.out.println("That position is taken. Please enter a different position 1-9");
            position = input.next();
            pos = convert(position);
        }

        return pos;
    }

    public int bestMoveByPlayer(TicTacToeBoard board, int player) {
        return getPositionFromUser(board, "Enter test value for bestMoveByPlayer");
    }

    public void playTicTacToe(int human) {
        TicTacToeBoard board = new TicTacToeBoard();
        ExpertTicTacToeGame expert = new ExpertTicTacToeGame();
        if (human == 1) {
            this.human = 1;
            this.computer = -1;
        }
        else {
            this.computer = 1;
            this.human = -1;
        }

        // while there is no tie or winner (game still going)
        while (board.winner() == 0 && !(board.tie())) {
            board.setPosition(getPositionFromUser(board, "Please enter the position (1-9)"), this.human);
            if (board.winner() == this.human || board.tie()) {
                break;
            }
            board.setPosition(expert.bestMoveByPlayer(board, computer), this.computer);
        }

        board.print();

        if (board.winner() == this.computer) {
            System.out.println("Computer " + convert(this.computer) + " wins");
        }
        else if (board.winner() == this.human) {
            System.out.println("Human " + convert(this.human) + " wins");
        }
        else {
            System.out.println("Tie");
        }
    }
    
    private int convert(String position) {
        int pos = 0;

        try {
            pos = Integer.parseInt(position);
        } 
        catch (NumberFormatException e) {
            System.out.println("Not a number: " + position);
        }

        return pos;
    }

    private char convert(int user) {
        if (user == -1) {
            return 'O';
        }
        else {
            return 'X';
        }
    }

}
