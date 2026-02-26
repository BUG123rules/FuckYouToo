public class Person
{
  
  private String firstName;
  private String lastName;
  private int age;
  private String ssn;
  
  public Person(String f, String l, int a, String s)
  {
    
    firstName = f;
    lastName = l;
    age = a;
    ssn = s;
  }
  
  public String toString()
  {
    
    return "SSN: " + ssn + "\n\tName: " + firstName + " " + lastName + "\n\tAge: " + age; 
  }
}