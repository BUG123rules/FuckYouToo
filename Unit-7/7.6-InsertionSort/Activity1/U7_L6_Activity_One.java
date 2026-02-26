public class U7_L6_Activity_One
{
  public static void sortAndPrintReverse(String[] arr)
  {
    
    for (int pos = 1; pos <= arr.length - 1; pos++)
    {
      
      String temp = arr[pos];
      int index = pos;
      
      
      while (index > 0 && temp.compareTo(arr[index - 1]) > 0)
      {
        arr[index] = arr[index - 1];
        index--;
      }
      arr[index] = temp;
      
      
      System.out.println("");
      for (String s : arr)
      {
        System.out.print(s + " ");
      }
    }
  }
}
