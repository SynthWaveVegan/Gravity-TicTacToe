import java.io.Serializable;

/**
 * this class represents the Board of the game
 * the board is a bidimensional array with
 * an attribute for the rows and another one
 * for the columns
 **/
public class Board implements Serializable {

    /*
     * attributes of the class
     * the rows and the columns of the board
     * a boolean variable winner that returns true when there is a winner
     * a boolean variable freeze that returns true when the user puase the game
     * the array of the game board made of type Character
     */

    private int row;
    private int column;
    private boolean winner;
    private boolean freeze;
    private Character[][] gameBoardMatrix;

    /*
     * constructor of the board
     * assigns the values of the attributes
     */
    public Board() {
        this.row = 6;
        this.column = 7;
        this.gameBoardMatrix = new Character[row][column];
        this.gameBoardMatrixFiller();
        this.winner = false;
        this.freeze = false;
    }

    /*
     * method that fills the game board
     * with empty spaces using two 'for' cycles that check
     * every spot of the array
     */
    private void gameBoardMatrixFiller() {
        for (int rowIndex = 0; rowIndex < this.row; rowIndex++) {
            for (int colIndex = 0; colIndex < this.column; colIndex++) {
                this.gameBoardMatrix[rowIndex][colIndex] = ' ';
            }
        }
    }

    /* getter and setter methods for the attributes */
    public void unfreeze() {
        this.freeze = false;
    }

    public boolean hasWinner() {
        return this.winner;
    }

    public boolean getFreeze() {
        return this.freeze;
    }

    public boolean getWinner() {
        return winner;
    }

    public Character[][] getgameBoardMatrix() {
        return gameBoardMatrix;
    }

    /*
     * public method that prints the actual board of the game
     * with borders for every spot and an empty space for
     * every box where the player can place their symbol
     * this method is also using two 'for' cycles
     * one for the rows and one for the columns
     */
    public void printPlacedSymbols() {
        System.out.println(" - - - - - - - - - - - - - - - ");
        for (int row = 0; row < gameBoardMatrix.length; row++) {
            System.out.print(" | ");
            for (int col = 0; col < gameBoardMatrix[0].length; col++) {
                System.out.printf("%c | ", gameBoardMatrix[row][col]);
            }
            System.out.println();
            System.out.println(" - - - - - - - - - - - - - - - ");
        }
        System.out.println("   0   1   2   3   4   5   6  ");
        System.out.println();
    }

    /**
     * public method with the player's symbol
     * and the board's column in input
     * this method checks every row, starting from the bottom,
     * and if the box at the last row corresponding to the column
     * chosen by the player is empty, it places the player's symbol
     * if not, it checks the row over the last one, until it finds
     * an empty spot in that column
     * if there isn't an empty spot or if the player input isn't
     * a valid column, it returns false
     * if the player's input is '-10' it returns false but
     * the freeze attribute returns true so that the game can be freezed
     * 
     * @param column the choosed column
     * @param symbol the symbol to insert
     * @return a boolean value
     * 
     * 
     * 
     **/
    public boolean makeMove(int column, Character symbol) {

        if (column == -10) {
            this.freeze = true;
            return false;
        }

        if ((column < 0) || (column >= gameBoardMatrix[0].length)) {
            return false;
        } else if (!(gameBoardMatrix[0][column].equals(' '))) {
            return false;
        }

        for (int row = gameBoardMatrix.length - 1; row >= 0; row--) {
            if (this.gameBoardMatrix[row][column].equals(' ')) {
                this.gameBoardMatrix[row][column] = symbol;
                this.printPlacedSymbols();
                return true;
            }

        }

        return false;
    }

    /**
     * public method with the player's symbol
     * and the game board array in input
     * this method checks every turn if there are
     * 4 symbols of the same players aligned by checking
     * the board with two 'for' cycles for each possibile combination
     * if this method finds a winner, it returns true and
     * the winner attribute also returns true
     *
     * @param symbol          the symbol we're checking
     * @param gameBoardMatrix the instance of the gameboard we're checking
     * @return a boolean value
     *
     **/
    public boolean checkWinOrDraw(char symbol, Character[][] gameBoardMatrix) {

        int playerNum = -1; // initialized with an impossible value, never hit by the game logic
        if (symbol == 'O')
            playerNum = 2;
        else if (symbol == 'X')
            playerNum = 1;

        /* checks for 4 across */
        for (int row = 0; row < gameBoardMatrix.length; row++) {
            for (int col = 0; col < gameBoardMatrix[0].length - 3; col++) {
                if (gameBoardMatrix[row][col] == symbol &&
                        gameBoardMatrix[row][col + 1] == symbol &&
                        gameBoardMatrix[row][col + 2] == symbol &&
                        gameBoardMatrix[row][col + 3] == symbol) {
                    this.winner = true;
                    System.out.printf("Player %d with symbol %c won!\n", playerNum, symbol);
                    return true;
                }
            }
        }
        /* checks for 4 up and down */
        for (int row = 0; row < gameBoardMatrix.length - 3; row++) {
            for (int col = 0; col < gameBoardMatrix[0].length; col++) {
                if (gameBoardMatrix[row][col] == symbol &&
                        gameBoardMatrix[row + 1][col] == symbol &&
                        gameBoardMatrix[row + 2][col] == symbol &&
                        gameBoardMatrix[row + 3][col] == symbol) {
                    this.winner = true;
                    this.winner = true;
                    System.out.printf("Player %d with symbol %c won!\n", playerNum, symbol);
                    return true;
                }
            }
        }
        /* checks upward diagonal */
        for (int row = 3; row < gameBoardMatrix.length; row++) {
            for (int col = 0; col < gameBoardMatrix[0].length - 3; col++) {
                if (gameBoardMatrix[row][col] == symbol &&
                        gameBoardMatrix[row - 1][col + 1] == symbol &&
                        gameBoardMatrix[row - 2][col + 2] == symbol &&
                        gameBoardMatrix[row - 3][col + 3] == symbol) {
                    this.winner = true;
                    this.winner = true;
                    System.out.printf("Player %d with symbol %c won!\n", playerNum, symbol);
                    return true;
                }
            }
        }
        /* checks downward diagonal */
        for (int row = 0; row < gameBoardMatrix.length - 3; row++) {
            for (int col = 0; col < gameBoardMatrix[0].length - 3; col++) {
                if (gameBoardMatrix[row][col] == symbol &&
                        gameBoardMatrix[row + 1][col + 1] == symbol &&
                        gameBoardMatrix[row + 2][col + 2] == symbol &&
                        gameBoardMatrix[row + 3][col + 3] == symbol) {
                    this.winner = true;
                    this.winner = true;
                    System.out.printf("Player %d with symbol %c won!\n", playerNum, symbol);
                    return true;
                }
            }
        }

        int possibleMove = 0;
        for (Character element : gameBoardMatrix[0]) {

            if ((element.equals(' '))) {
                possibleMove += 1;
            }
        }
        if (possibleMove == 0){
            System.out.println("Draw");
            return true;
        }

        return false;
    }

}
