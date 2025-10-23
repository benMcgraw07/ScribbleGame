import java.util.Scanner;
import java.io.*;

/**
 * Main class for game entry point
 */

public class Game
{
    private static Grid g1 = new Grid();
    private static Player[] players;
    private int playerIndex = 0;
    
    /**
     * Main method to run the game (different operations)
     */
    
    public static void main(String[] args)
    {
        Grid g1 = new Grid();
        Scanner s = new Scanner(System.in); 
        boolean exit = false;
        
        
        
        while (exit == false)
        {
            int menuChoice = getMenuChoice();
            switch (menuChoice)
            {
                case 1:
                    startGame();
                    System.out.println();
                    System.out.println("----------------------------------------------------------");
                    break;
                case 2:
                    System.out.println("c2");
                    g1.displayGameGrid();
                    g1.loadGridFromFile("gridData.txt");
                    g1.displayGameGrid();
                    System.out.println("----------------------------------------------------------");
                    break;
                case 3: 
                    displayHelpInstructions();
                    System.out.println("----------------------------------------------------------");
                    break;
                case 4:
                    System.out.println("----------------------------------------------------------");
                    System.out.println("Thank you, user. Exiting the program...");
                    exit = true;
                    System.out.println("----------------------------------------------------------");
                    break;
                default:
                    System.out.println("Invalid choice! Please choose a valid option.");
            }
        }
    }
    
    /**
     * getMenuChoice method displays menu and reads in choice from user
     * 
     * @return the users choice (int value)
     */
    
    public static int getMenuChoice() {
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Please choose one of the following options:");
        System.out.println("1. Start Game");
        System.out.println("2. Load Game");
        System.out.println("3. Help/Instructions");
        System.out.println("4. Exit");
        
        
        System.out.print("Enter your choice (1-4): ");
        int choice = scanner.nextInt();
        return choice;
    }
    
    /**
     * method - display help/instructions
     */
    
    public static void displayHelpInstructions()
    {
        String helpInstructions = """
        ========================= HELP / INSTRUCTIONS =========================
        Welcome to Scribble. The goal is to be the player that reaches 100
        points first on the 15x15 grid
        
        ----------------------------1. GAMEPLAY--------------------------------
        1.1. Players take turns in order from Player 1 to Player 4.
        1.2. On each turn:
            - Enter the word you want to place.
            - Specify the starting position [x, y] on the board.
            - Choose the direction: Horizontal (H) or Vertical (V).
            - Points for the word will be added to your score.
        1.3. The game ends when a player reaches 100 points.
        
        ------------------------2. FIRST TURN RULES----------------------------
        2.1. First word must be atleast 2 letters long
        2.2. The first, last or middle letter(s) must be placed on the center 
             square [8][8]
        
        -------------------------3. NEXT TURN RULES----------------------------
        3.1. Words must connect to words already on the board (by the first or 
             last letter)
        3.2. Words can only be placed horizontally or veritcally 
        3.3. Words cant go outside the 15x15 grid
        3.4. Words cant go over existing words unless letters match
        
        -------------------------4. SCORING SYSTEM-----------------------------
        4.1. Point value for each letter:
            - A, E, I, O, U, L, N, S, T, R: 1 point
            - D, G: 2 points
            - B, C, M, P: 3 points
            - F, H, V, W, Y: 4 points
            - K: 5 points
            - J, X: 8 points
            - Q, Z: 10 points
        
        -----------------------5. SAVING AND LOADING---------------------------
        - You can save the game at the end of any turn to continue later.
        - Use the 'Load Game' option from the menu to resume.
    
        ------------------------6. CONTROLS/INPUTS------------------------------
        1. Enter words in uppercase or lowercase (case does not matter).
        2. Specify the starting position as [row, column] (e.g., [5, 7]).
        3. Choose 'H' for horizontal or 'V' for vertical placement.
        4. Horizontal placement is from left to right (from start square)
        5. Vertical placement is from top to bottom (from start square)
    
        Example Input:
            - Word: "CAT"
            - Start: x,y (only seperate with a comma)
            - Direction: H
            
        =======================================================================
        """;
        System.out.println(helpInstructions);
        
    }
    
    public static void startGame()
    
    {
        Grid g1 = new Grid();
        Scanner s = new Scanner(System.in);
        //array of player objects depending on playerAmt
        Player[] players;
        int playerAmt = 0;
        
        while (playerAmt < 2 || playerAmt > 4)
        {
            System.out.print("How many players (2-4): ");  
            if (s.hasNextInt())
            {
                playerAmt = s.nextInt();
                s.nextLine();
                if ((playerAmt < 2) || (playerAmt > 4))
                {
                    System.out.println("Must be a valid input between 2-4 to start the game");
                }
            }else 
            {
                System.out.println("Must be a valid input between 2-4 to start the game");
                s.nextLine();
            }
        }
        
        players = new Player[playerAmt];
        
                
        for (int i = 0; i < playerAmt; i++)
        {
            System.out.print("player name for player("+(i+1)+"): ");
            String pName = s.nextLine();
            players[i] = new Player(pName);
        }
                
        g1.displayGameGrid();
        for (int i = 0; i < playerAmt; i++)
        {
            System.out.println("Player("+(i+1)+") | " + players[i].getName() + "'s Score: " + players[i].getScore());
        }
        
        //while loop this
        boolean firstTurn = true;
        for (int i = 0; i < playerAmt; i++)
        {
            System.out.println("player("+(i+1)+")'s turn: ");
            //playTurn(playerAmt, firstTurn);
            firstTurn = false;
        }
        
    }
    
    /*public static void playTurn(Grid grid,  int aPlayerAmt, boolean aFirstTurn)
    {
        Scanner s = new Scanner(System.in);
        String[][] gridA = grid.getGameGrid();
        
        
        if (aFirstTurn == true)
        {
            System.out.println("This is the first turn (see game rules)");
            //word entry
            System.out.print("Word: ");
            String word = s.nextLine();
            word = word.toLowerCase();
            System.out.println(word);
            char firstLetter = word.charAt(0);
            System.out.println(firstLetter);
            //position entry
            System.out.println("Enter the x and y for start position");
            System.out.print("Position x: ");
            int startPositionX = s.nextInt();
            System.out.print("Position y: ");
            int startPositionY = s.nextInt();
            /*if (startPositionX < 1 || startPositionX > 15 || startPositionY < 1 || startPositionY > 15)
            {
                System.out.println("Invalid choice must x and y must fit on the grid");
            }
            System.out.println("["+startPositionX+", "+startPositionY+"]");
            
            
        }else
        {
            System.out.println("Enter Word: ");
            String word = s.nextLine();
            System.out.print(word);
            System.out.println(word);
            char firstLetter = word.charAt(0);
            System.out.println(firstLetter);
        }
            
    }*/
    
    private static void saveGame()
    {
        g1.saveGridToFile("gridData.txt");
        for (int i = 0; i < players.length; i++)
        {
            players[i].savePlayerToFile("player" + i + ".txt");
        }
        System.out.println("Game saved successfully.");
    }
    
    private static void loadGame()
    {
        g1.loadGridFromFile("grid.txt");
        File playerFile;
        players = new Player[4];
        for (int i = 0; i < players.length; i++)
        {
            playerFile = new File("player" + i);
        }
    }
         
        
}

