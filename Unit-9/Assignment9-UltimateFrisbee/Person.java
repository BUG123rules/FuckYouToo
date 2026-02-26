public class Person
{
  
  private String firstName;
  private String lastName;
  
  
  public Person(String firstName, String lastName)
  {
    
    this.firstName = firstName;
    this.lastName = lastName;
  }
  
  
  public int throwDisc(int pow)
  {
    
    pow = Math.max(pow, 1);
    pow = Math.min(pow, 10);
    
    return pow * 2;
  }
  
  
  public String toString()
  {
    return lastName + ", " + firstName;
  }
}