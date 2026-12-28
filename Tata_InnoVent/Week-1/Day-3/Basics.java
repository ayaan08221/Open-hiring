import java.util.Scanner;
public class Basics {
 public static void main(String[] args) {
  int age=19; double height=1.72; float temperature=28.5f; char grade='A'; String name="Ayaan"; boolean learning=true;
  System.out.println("Name: "+name); System.out.println("Age: "+age); System.out.println("Height: "+height);
  System.out.println("Temperature: "+temperature); System.out.println("Grade: "+grade); System.out.println("Learning: "+learning);
  double converted=age; int whole=(int)height; System.out.println("Widened age: "+converted); System.out.println("Narrowed height: "+whole);
  int a=17,b=5; System.out.println("Arithmetic: "+(a+b)+", "+(a-b)+", "+(a*b)+", "+(a/b)+", "+(a%b));
  System.out.println("Comparison: "+(a>b)+", "+(a==b)); System.out.println("Logical: "+((a>b)&&(b>0))+", "+((a<0)||(b>0)));
  try(Scanner scanner=new Scanner(System.in)){System.out.print("Enter your name: ");String inputName=scanner.nextLine();System.out.println("Welcome, "+inputName+"!");}
 }
}
