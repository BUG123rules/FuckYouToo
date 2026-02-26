public class UltimatePlayer extends Person
{
  
  private int jerseyNumber;
  private String position;
  
  private static int playerCount = 1;
  
  
  public UltimatePlayer(String firstName, String lastName, String position)
  {
    
    super(firstName, lastName);
    
    this.jerseyNumber = playerCount++;
    
    if (position.matches("handler|cutter"))
    {
      this.position = position;
    }
    else
    {
      this.position = "handler";
    }
  }
  
  
  public String getPosition()
  {
    return position;
  }
  
  
  public int throwDisc(int pow)
  {
    
    pow = Math.max(pow, 1);
    pow = Math.min(pow, 10);
    
    return pow * 4;
  }
  
  
  public String toString()
  {
    
    return super.toString() + "\n   Jersey #: " + jerseyNumber + "\n   Position: " + position;
  }
}