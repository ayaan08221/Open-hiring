import java.util.Scanner;
public class SumOfNaturalNumbers {
 public static void main(String[] args){try(Scanner sc=new Scanner(System.in)){System.out.print("Enter n (n >= 0): ");int n=sc.nextInt();
 if(n<0)System.out.println("Enter a non-negative integer");else{long sum=0;for(int i=1;i<=n;i++)sum+=i;System.out.println("Sum: "+sum);}}}
}
