import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class Grid
{
    private String [][] gameGrid = new String [15][15];
    private String[] gridIndex = {"1","2","3","4","5","6","7","8","9","10","11","12","13","14","15"};
    
    /**
     * Constructor - initiliase all values in grid to empty (0)
     */
    public Grid()
    {
        resetGrid();
    }
    
    public void resetGrid(){
        for (int i = 0; i < gameGrid.length; i++)
        {
            for (int j = 0; j < gameGrid[i].length; j++)
            {
            gameGrid[i][j] = " ";
            }
        }
    }
     
    
    /**
     * method - display the table
     */
    
    public void displayGameGrid()
    {
        System.out.println("Game Grid:");
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("%-4s", "");
        for (String gridIndex : gridIndex)
        {
            System.out.printf("%-4s", gridIndex);
        }
        System.out.println();
        System.out.println("-----------------------------------------------------------------");
        for (int i = 0; i < gameGrid.length; i++)
        {
            if (Integer.parseInt(gridIndex[i]) < 10){
                System.out.printf("%-4s", gridIndex[i] +" |");
            }else{
            System.out.printf("%-4s", gridIndex[i] +"|");
            }
            for (int j = 0; j < gameGrid[i].length; j++)
            {
                System.out.printf("%-4s", ""+gameGrid[i][j]+ " | " );
            }
            System.out.println("\n-----------------------------------------------------------------");
        }
    }
    
    public boolean placeWord(String word, int x, int y, char direction)
    {
        if (direction == 'H' && y + word.length() <= 15) 
        {
            for (int i =0; i < word.length(); i++)
            {
                if (!gameGrid[x][y+i].equals(" ") && !gameGrid[x][y+i].equals(String.valueOf(word.charAt(i)))) 
                {
                    return false;
                }
            }
            for (int i = 0; i < word.length(); i++)
            {
                gameGrid[x][y+i] = String.valueOf(word.charAt(i));
            }
            return true;
        }
        else if (direction == 'V' && x <=15) 
        {
            for (int i = 0; i < word.length(); i++)
            {
                if (!gameGrid[x+i][y].equals(" ") && !gameGrid[x+i][y].equals(String.valueOf(word.charAt(i))))
                {
                    return false;
                }
            }
            for (int i = 0; i < word.length(); i++)
            {
                gameGrid[x+i][y] = String.valueOf(word.charAt(i));
            }
            return true;
        }
        return false;
    }
    
    
    public void saveGridToFile(String file)
    {
        FileOutputStream outputStream = null;
        PrintWriter printWriter = null;
        try
        {
            outputStream = new FileOutputStream(file);
            printWriter = new PrintWriter(outputStream);
            
            for (int i = 0; i < gameGrid.length; i++)
            {
                String line = "";
                for (int x = 0; x < gameGrid[i].length; x++)
                {
                    line += gameGrid[i][x];
                }
                printWriter.println(line);
            }
            System.out.println("Data saved successfully to "+file);
        }
        catch (IOException e) 
        {
            System.out.println("Sorry, there has been a problem opening or writing to the file");
            System.out.println("\t" + e);
        }
        finally 
        {
            if (printWriter != null) 
            {
                printWriter.close();
            }
        }
    }
    
    public void loadGridFromFile(String file){
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;
        
        try {
            fileReader = new FileReader(file);
            bufferedReader = new BufferedReader(fileReader);
            String nextLine = bufferedReader.readLine();
            int xIndex = 0;
            

            while ((nextLine) != null && xIndex < gameGrid.length) 
            {
                for (int yIndex = 0; yIndex < nextLine.length() && yIndex < gameGrid[xIndex].length; yIndex++) 
                {
                    gameGrid[xIndex][yIndex] = String.valueOf(nextLine.charAt(yIndex));
                }
                xIndex++;
            }
            System.out.println("Grid loaded successfully from " + file);
        } catch (FileNotFoundException e) 
        {
            System.out.println("Sorry, your file was not found.");
        } catch (IOException e) 
        {
            System.out.println("Sorry, there has been a problem reading the file.");
        } finally 
        {
            if (bufferedReader != null) 
            {
                try 
                {
                    bufferedReader.close();
                } catch (IOException e) 
                {
                    System.out.println("Sorry, there has been a problem closing the file.");
                }
            }
        }
    }
}


