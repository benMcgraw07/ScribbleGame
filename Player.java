import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class Player
{
    private String name;
    private int score;

    //constrcutors
    /**
     * constructor - Player defualt constructor
     */
    public Player()
    {
        name = "";
        score = 0;
    }
    
    /**
     * constructor - the constructor for only name 
     */
    public Player(String aName)
    {
        name = aName;
        score = 0;
    }
    
    //accessors(getters)
    /**
     * get player name
     * 
     * @return the players name
     */
    public String getName()
    {
        return name;
    }
    
    /**
     * get player score
     * 
     * @return players score
     */
    public int getScore()
    {
        return score;
    }
    
    //mutators(setters)
    /**
     * set player name 
     * 
     * @param newName is a place holder to set the players name
     */
    public void setName(String newName)
    {
        name = newName;
    }
    
    /**
     * set player score 
     * 
     * @param newScore is a place holder to set the players Score
     */
    public void setScore(int newScore)
    {
        score = newScore;
    }
    
    public void addScore(int points) 
    {
        score += points;
    }
    
    //load player data
    public void loadPlayerToFile(String file, Player player)
    {
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;
        try
        {
            fileReader = new FileReader(file);
            bufferedReader = new BufferedReader(fileReader);
            
            String playerName = bufferedReader.readLine();
            int playerScore = Integer.parseInt(bufferedReader.readLine());
            
            player.setName(playerName);
            player.setScore(playerScore);
            
            System.out.println("Player data succesfully loaded from"+file);
        }catch (FileNotFoundException e)
        {
            System.out.println("Sorry, your file was not found.");
        }
        catch (IOException e)
        {
            System.out.println("Sorry, there has been a problem opening or reading from the file");
        }
        finally
        {
            if (bufferedReader != null)
            {
                try
                {
                    bufferedReader.close();
                }
                catch (IOException e)
                {
                    System.out.println("Sorry, there has been a problem closing the file");
                }
            }
        }
    }
    
    //save player data
    
    public void savePlayerToFile(String file)
    {
        FileOutputStream outputStream = null;
        PrintWriter printWriter = null;
        try
        {
            outputStream = new FileOutputStream(file);
            printWriter = new PrintWriter(outputStream);
            
            System.out.println("Player data succesfully saved to "+file);
        }catch (IOException e)
        {
            System.out.println("Sorry, there has been a problem opening or writing to the file");
            System.out.println("\t" + e);
        } finally 
        {
            if (printWriter != null) 
            {
                printWriter.close();
            }
        }
    }
    
}