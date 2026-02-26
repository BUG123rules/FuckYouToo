public class Captain extends UltimatePlayer
{
  
  
  private boolean type;

  
  public Captain(String firstName, String lastName, String position, boolean type)
  {
    
    super(firstName, lastName, position);
    
    this.type = type;
  }
  
  
  public int throwDisc(int pow)
  {
    
    pow = Math.max(pow, 1);
    pow = Math.min(pow, 10);
    
    return pow * 5;
  }
  
  
  public String toString()
  {
    
    return super.toString() + "\n   Captain: " + (type ? "offense" : "defense");
  }
}