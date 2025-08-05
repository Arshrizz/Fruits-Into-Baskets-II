import java.util.Scanner;
class Solution 
{
  public int numOfUnplacedFruits(int fruits[], int baskets[]) 
  {
    boolean isBasketUsed[] = new boolean[baskets.length];
    int c = 0;
    for (int i = 0; i < fruits.length; i++) 
    {
      int current = fruits[i];
      boolean fruitWasPlaced = false;
      for (int j = 0; j < baskets.length; j++) 
      {
        if (!isBasketUsed[j] && baskets[j] >= current) 
        {
          isBasketUsed[j] = true; 
          fruitWasPlaced = true;   
          break;                   
        }
      }
      if (!fruitWasPlaced) 
        c++;
    }
    return c;
  }

  public static void main(String args[]) 
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of fruits:");
    int n = sc.nextInt();
    int fruits[] = new int[n];
    System.out.println("Enter the quantities of fruits:");
    for (int i = 0; i < n; i++)
      fruits[i] = sc.nextInt();
    System.out.println("Enter the number of baskets:");
    int m = sc.nextInt();
    int baskets[] = new int[m];
    System.out.println("Enter the capacities of baskets:");
    for (int i = 0; i < m; i++)
      baskets[i] = sc.nextInt();
    Solution sol = new Solution();
    System.out.println("Number of unplaced fruits: " + sol.numOfUnplacedFruits(fruits, baskets));
    sc.close();
  }
}