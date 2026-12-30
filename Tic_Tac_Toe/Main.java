package Tic_Tac_Toe;

import java.util.*;

class Game {
    Queue<Player> q = new ArrayDeque<>();
    Board b;
    Rule r;
    int row;
    int col;

    Game(Board b, Rule r) {
        this.b = b;
        this.r = r;
    }

    public void addPlayer(Player p) {
        q.add(p);
    }

    public void Game() {
        if (q.size() != 2) {
            System.out.println("A game requires exactly two players.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        printBoard();
        while (true) {
            Player player = q.peek();
            System.out.printf("%s (%c)'s turn.%n", player.name, player.s.getSymbol());
            Play(scanner);
            if (!r.isValid(b, row, col)) {
                System.out.println("Invalid move. Choose an empty cell from 1 to " + b.n + ".");
                continue;
            }

            b.PlaceSymbol(player.s, row, col);
            printBoard();
            if (r.checkWin(b, player.s)) {
                System.out.println(player.name + " (" + player.s.getSymbol() + ") wins!");
                break;
            }
            if (r.checkDraw(b)) {
                System.out.println("Match draw.");
                break;
            }

            q.remove();
            q.add(player);
        }
    }

    public void Play(Scanner scanner) {
        System.out.println("Enter row (1-" + b.n + "):");
        row = scanner.nextInt() - 1;
        System.out.println("Enter column (1-" + b.n + "):");
        col = scanner.nextInt() - 1;
    }

    private void printBoard() {
        for (List<Symbol> boardRow : b.board) {
            for (int column = 0; column < boardRow.size(); column++) {
                System.out.print(boardRow.get(column).getSymbol());
                if (column < boardRow.size() - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }
    }
}

class Board {
    int n;
    Symbol s;
    List<List<Symbol>> board;

    Board(int n) {
        this.n = n;
        board = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            List<Symbol> row = new ArrayList<>(n);
            for (int j = 0; j < n; j++) {
                row.add(new Symbol('_'));
            }
            board.add(row);
        }
    }

    public void PlaceSymbol(Symbol s, int row, int col) {
        board.get(row).set(col, s);
    }

}

class Symbol {
    char Mark;

    public Symbol(char Mark) {
        this.Mark = Mark;
    }
    public char getSymbol(){
        return Mark;
    }
}

abstract class Rule {
    abstract boolean checkWin(Board b, Symbol s);

    abstract boolean checkDraw(Board b);

    abstract boolean isValid(Board b, int row, int col);
}

class StandardRule extends Rule {
    public boolean checkWin(Board b, Symbol s) {
        return checkRow(b, s) || checkCol(b, s) || checkDiagonal(b, s);
    }

    private boolean checkRow(Board b, Symbol s) {
        for (int i = 0; i < b.n; i++) {
            boolean rowMatches = true;
            for (int j = 0; j < b.n; j++) {
                if (!matches(b.board.get(i).get(j), s)) {
                    rowMatches = false;
                    break;
                }
            }
            if (rowMatches) {
                return true;
            }
        }
        return false;
    }

    private boolean checkCol(Board b, Symbol s) {
        for (int j = 0; j < b.n; j++) {
            boolean colMatches = true;
            for (int i = 0; i < b.n; i++) {
                if (!matches(b.board.get(i).get(j), s)) {
                    colMatches = false;
                    break;
                }
            }
            if (colMatches) {
                return true;
            }
        }
        return false;
    }

    private boolean checkDiagonal(Board b, Symbol s) {
        boolean mainDiagonalMatches = true;
        boolean antiDiagonalMatches = true;
        for (int i = 0; i < b.n; i++) {
            if (!matches(b.board.get(i).get(i), s)) {
                mainDiagonalMatches = false;
            }
            if (!matches(b.board.get(i).get(b.n - 1 - i), s)) {
                antiDiagonalMatches = false;
            }
        }
        return mainDiagonalMatches || antiDiagonalMatches;
    }

    private boolean matches(Symbol boardSymbol, Symbol playerSymbol) {
        return boardSymbol != null && playerSymbol != null
                && boardSymbol.getSymbol() == playerSymbol.getSymbol();
    }

    public boolean checkDraw(Board b) {
        for(int i=0;i<b.n;i++){
            for(int j=0;j<b.n;j++){
                if(b.board.get(i).get(j).getSymbol()=='_'){
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isValid(Board b, int row, int col) {
        if (row < 0 || row >= b.n || col < 0 || col >= b.n) {
            return false;
        }
        return b.board.get(row).get(col).getSymbol() == '_';
    }
}

class Player {
    int id;
    String name;
    Symbol s;
    int Score;
}

public class Main {
    public static void main(String[] args) {
        Board board = new Board(3);
        Game game = new Game(board, new StandardRule());

        Player playerX = new Player();
        playerX.id = 1;
        playerX.name = "Player 1";
        playerX.s = new Symbol('X');
        game.addPlayer(playerX);

        Player playerY = new Player();
        playerY.id = 2;
        playerY.name = "Player 2";
        playerY.s = new Symbol('Y');
        game.addPlayer(playerY);

        game.Game();
    }
}
