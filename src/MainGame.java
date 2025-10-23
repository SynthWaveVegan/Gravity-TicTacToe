import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

/**
 * this class represent the Game 
 * holding game logic, loops and file handling 
 **/
public class MainGame{

    /**
     * 
     * Main method of the game
     * represents the basic of the gamelogic 
     * holding a gameloop, object instances and serializations 
     * @throws IOException if savefile is not found when serializing 
     * @throws ClassNotFoundException if class is not found when deserializing
     */
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        
        Scanner in = new Scanner(System.in);

        Board b1 = new Board();

        //Intro screen 
        System.out.println();
        System.out.println("Welcome to Gravity TicTacToe!");
        System.out.println();
        

        /*
         * checks if there is an old game, if that is true 
         * it asks the user what to do, 
         * if input is 1 the old game gets loaded 
         * if input is 0 a new board is initialized 
         * 
         */
        File f = new File("old.txt"); 
        if (f.exists()){
            System.out.println("1 to resume old game 0 to start a new one");

            int selection = in.nextInt();
            if (selection == 1){
                FileInputStream fileInputStream = new FileInputStream("old.txt");
		        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
		        b1 = (Board) objectInputStream.readObject();
                b1.unfreeze();
                b1.printPlacedSymbols();
		        objectInputStream.close(); 
            }else{
                System.out.println("starting a new game");
                System.out.println("Now playing on that board");
                b1.printPlacedSymbols();
            }

        }else{
                System.out.println("starting a new game");
                System.out.println("Now playing on that board");
                b1.printPlacedSymbols();
        }
        

       
        /**
         * player instances
         */
        Player p1 = new Player('X', b1);
        Player p2 = new Player('O', b1);

        


        /**
         * every player is asked for a move until the game is freezed or there is a winner 
         * if a suspended game is resumed and won, the save file is deleted in order to let
         * the next game to create another one (only one savegame is possible)
         */
        boolean nextTurn = true;
        while (!(b1.hasWinner()) && !(b1.getFreeze())) {

            System.out.println();
            System.out.println("Player 1 insert a valid column or insert -10 to quit");
            nextTurn = p1.actionSelector(in.nextInt(), b1);
            b1.checkWinOrDraw(p1.getSymbol(), b1.getgameBoardMatrix());

            if (nextTurn == true && !(b1.hasWinner())){
                System.out.println("Player 2 insert a valid column or insert -10 to quit");
                nextTurn = p2.actionSelector(in.nextInt(), b1);
                b1.checkWinOrDraw(p2.getSymbol(), b1.getgameBoardMatrix());
            }

            if (b1.getFreeze()){
                FileOutputStream fileOutputStream = new FileOutputStream("old.txt");
		        ObjectOutputStream objectOutputSteam = new ObjectOutputStream(fileOutputStream);
		        objectOutputSteam.writeObject(b1);
		        objectOutputSteam.close();
            }


        }
        if (b1.hasWinner()){
            f.delete();
            System.out.println("Game Over");
        }

    }
}