public class U6_L3_Activity_Two
{ 
  public static void removeVowels(String[] words)
  {
    
    String noVowels = "";

    
    for (int i = 0; i < words.length; i++)
    {
      
      noVowels = "";
      for (int j = 0; j < words[i].length(); j++)
      {
        
        if (words[i].substring(j, j + 1).matches("a|e|i|o|u"))
        {
          noVowels += "";
        }
        
        else
        {
          noVowels += words[i].substring(j, j + 1);
        }
      }
      
      System.out.print("\n" + noVowels);
    }
  }
}
