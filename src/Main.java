public class Main {
    public static void main(String[] args) {
        TicTacToeBoard board = new TicTacToeBoard();
        board.setPosition(2, 1);
        board.setPosition(5, 1);
        board.setPosition(9, 1);
        board.setPosition(1, -1);
        board.setPosition(4, -1);
        board.setPosition(3, -1);
        board.setPosition(8, -1);
        board.setPosition(7, 1);
        board.setPosition(6, 1);
        board.print();
        System.out.println("The square at 1 is " + board.getPosition(1));
        System.out.println("WInner is " + board.winner());
        System.out.println("tie? " + board.tie());
        System.out.println();
        System.out.println("new board is (its the same)");
        TicTacToeBoard b2 = board.copy();
        b2.print();
    }
}
