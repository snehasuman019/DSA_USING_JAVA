// package Rev Prac;
 import java.util.*;

public class CountDigi {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter a number: ");
      int num = sc.nextInt();
      int count =0;
      while(num>0){
         num = num/10;
         count++;
      }
    System.out.println("Number of digits: " + count);
   } 
}
 