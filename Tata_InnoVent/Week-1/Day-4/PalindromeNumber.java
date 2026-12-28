import java.util.Scanner;
public class PalindromeNumber {
 public static void main(String[] args){try(Scanner sc=new Scanner(System.in)){System.out.print("Enter an integer: ");int n=sc.nextInt(),original=n,reversed=0,value=Math.abs(n);
 while(value>0){reversed=reversed*10+value%10;value/=10;}
 System.out.println(n>=0&&original==reversed?"Palindrome":"Not a palindrome");}}
}
