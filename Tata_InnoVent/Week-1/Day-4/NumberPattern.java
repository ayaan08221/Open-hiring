import java.util.Scanner;
public class NumberPattern {
 public static void main(String[] args){try(Scanner sc=new Scanner(System.in)){System.out.print("Enter rows (1-9): ");int rows=sc.nextInt();
 if(rows<1||rows>9){System.out.println("Rows must be from 1 to 9");return;}
 for(int i=1;i<=rows;i++){for(int j=1;j<=i;j++)System.out.print(j+" ");System.out.println();}}}
}
