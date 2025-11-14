import java.util.Scanner;
class Simplecalculator
{
  static void operator(int a,int b,String ch)
  {
    if(ch.equals("+"))
    {
     System.out.println("Your answer is: "+(a+b));
    }
    else if(ch.equals("-"))
    {
      System.out.println("Your answer is: "+(a-b));
    }
    else if(ch.equals("*"))
    {
       System.out.println("Your answer is: "+(a*b));
    }
    else if(ch.equals("/"))
    {
      System.out.println("Your answer is: "+(a/b));
    }
    else
    {
      System.out.println("Invalid operator");
    }
  }
  public static void main(String args[])
  {
     Scanner sc=new Scanner(System.in);
     System.out.print("Enter first number: ");
     int a=sc.nextInt();
     System.out.print("Enter second number: ");
     int b=sc.nextInt();
     System.out.println("Enter an operator(+, -, *, /)");
     String ch=sc.next();
     operator(a,b,ch);
  }
}
  