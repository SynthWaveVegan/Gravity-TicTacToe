/**
 * class that represents the player of the game
 * every player has their own symbol 
 **/
public class Player {

    /**
     * player's attributes, the symbol on the board
     * and the object of the board where they can place the symbol
     **/
    private char symbol;

    private Board b1;

    //getter and setter method for the board
    public char getSymbol() {
        return symbol;
    }
    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    /**
     * constructor that gets in input the symbol 
     * and the shared board
     * each player will have assigned a different symbol in the main class
     *
     * @param symbol the player symbol
     * @param b1 the instance of the board 
     * 
     *     
    */
    public Player(char symbol, Board b1){
   
        this.symbol = symbol;
        this.b1 = b1;
    }
   
    /**
     * public method that implements the makeMove method from the
     * Board class
     * this method checks the makeMove method and if it returns false
     * it skips the turn and gives it to the other player
     * if it return false and the freeze attribute returns true
     * it returns false and pauses the game 
     * 
     * @param action the action choosed (either a column selected or the code to exit) 
     * @param b1 the game board instance
     * 
     **/
    public boolean actionSelector(int action, Board b1){
        boolean check = b1.makeMove(action, this.symbol);
        if (check == false && !(b1.getFreeze())){
            System.out.println("Invalid move (column full or non-existent index)\nSKIPPING TURN");
            System.out.println();
            return true;
        }else if ((check == false && (b1.getFreeze()))){
            System.out.println("stopping current game");
            System.out.println();
            return false;
        }
        return true;
    }

}