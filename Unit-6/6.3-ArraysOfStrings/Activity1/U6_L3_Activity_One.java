public class U6_L3_Activity_One
{
  public static String findShortest(String[] words)
  {
    
    String shortestWord = words[1];
    
    
    for (int i = 0; i < words.length; i++)
    {
      if (words[i].length() < shortestWord.length())
      {
        shortestWord = words[i]; 
      }
    }
    
    
    return shortestWord;
  }
}
