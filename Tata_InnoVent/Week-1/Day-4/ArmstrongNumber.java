import java.util.Scanner;
public class ArmstrongNumber {
 public static void main(String[] args){try(Scanner sc=new Scanner(System.in)){System.out.print("Enter a non-negative integer: ");int n=sc.nextInt();
 if(n<0){System.out.println("Invalid input");return;}int digits=String.valueOf(n).length(),value=n;long sum=0;
 do{int digit=value%10;sum+=(long)Math.pow(digit,digits);value/=10;}while(value>0);
 System.out.println(sum==n?"Armstrong number":"Not an Armstrong number");}}
}
