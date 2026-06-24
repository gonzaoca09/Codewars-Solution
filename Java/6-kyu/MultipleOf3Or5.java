/* 
Problem description: If we list all the natural numbers below 10 that are multiples of 3 or 5, we get 3, 5, 6 and 9. The sum of these multiples is 23.

Finish the solution so that it returns the sum of all the multiples of 3 or 5 below the number passed in.

Note: If a number is a multiple of both 3 and 5, only count it once.
*/

public class Solution {

  public int solution(int number) {
    if(number==0){
      return 0;
    }
    return solution(number, number-1);
  }
  
  public static int solution(int hasta, int number){
    
    if(number == 0){
      return 0;
    } else if (number%3 == 0 && number%5==0){
      return number + solution(hasta,number-1);
    } else if(number%3 == 0){
      return number + solution(hasta,number-1);
    } else if(number%5 == 0){
      return number + solution(hasta,number-1);
    }
      
    return solution(hasta,number-1);
  }
}