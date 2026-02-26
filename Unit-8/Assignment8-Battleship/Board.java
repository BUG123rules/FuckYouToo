public class Board
{
  
  private String[][] squares;

  
  public Board()
  {
    
    squares = new String[10][10];
    
    for (int row = 0; row < squares.length; row++)
    {
      for (int col = 0; col < squares[0].length; col++)
      {
        squares[row][col] = "-";
      }
    }
  }

  
  public String toString()
  {
    
    String output = "";
    
    for (int row = 0; row < squares.length; row++)
    {
      for (int col = 0; col < squares[0].length; col++)
      {
        output += squares[row][col] + " ";
      }
      output += "\n";
    }
    return output;
  }

  
  public boolean addShip(int row, int col, int len, boolean horizontal)
  {
    
    if (row < 0 || col < 0 || row >= squares.length || col >= squares[0].length)
      return false;
    
    if (horizontal)
    {
      
      if (col + len > squares.length)
        return false;
      for (int c = col; c < col + len; c++)
      {
        if (!squares[row][c].equals("-"))
          return false;
      }
      
      for (int c = col; c < col + len; c++)
      {
        squares[row][c] = "b";
      }
    }
    
    else
    {
      
      if (row + len > squares.length)
        return false;
      for (int r = row; r < row + len; r++)
      {
        if (!squares[r][col].equals("-"))
          return false;
      }
      
      for (int r = row; r < row + len; r++)
      {
        squares[r][col] = "b";
      }
    }
    
    return true;
  }

  
  public boolean foundShip(int len)
  {
    
    for (int row = 0; row < squares.length; row++)
    {
      
      int count = 0;
      while (count < squares[0].length)
      {
        
        int foundLen = 0;
        
        while (count < squares[0].length && squares[row][count].equals("b"))
        {
          foundLen++;
          count++;
        }
        if (foundLen == len)
          return true;
        
        foundLen = 0;
        count++;
      }
    }
    
    for (int pos = 0; pos < squares[0].length; pos++)
    {
      
      int counter = 0;
      while (counter < squares.length)
      {
        
        int foundLen = 0;
        
        while (counter < squares.length && squares[counter][pos].equals("b"))
        {
          foundLen++;
          counter++;
        }
        if (foundLen == len)
          return true;
        
        foundLen = 0;
        counter++;
      }
    }
    
    return false;
  }

  
  public int shoot(int row, int col)
  {
    
    if (row < 0 || col < 0 || row >= squares.length || col >= squares[0].length)
      return -1;
    
    if (squares[row][col].equals("-"))
    {
      squares[row][col] = "m";
      return 0;
    }
    
    if (squares[row][col].equals("b"))
    {
      squares[row][col] = "x";
      return 1;
    }
    
    return 2;
  }

  
  public boolean gameOver()
  {
    
    for (int row = 0; row < squares.length; row++)
    {
      for (int col = 0; col < squares[0].length; col++)
      {
        if (squares[row][col].equals("b"))
          return false;
      }
    }
    
    return true;
  }
}
