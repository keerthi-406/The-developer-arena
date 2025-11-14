//Final program, In this i am using operators,methods,variables,datatypes, user input and output,class,object

import java.util.Scanner;
class Final_Example_program
{
   Scanner sc=new Scanner(System.in);
  void sum()
  {

    System.out.println("Enter your first number");
    int a=sc.nextInt();
    System.out.println("Enter your second number");
    int b=sc.nextInt();
    System.out.println("Your sum is: "+(a+b));
  }

  public static void main(String args[])
  {
      
     Final_Example_program obj=new Final_Example_program();
     obj.sum();
     System.out.println("Enter your age");
     int age=obj.sc.nextInt();
     if(age>=18)
     {
       System.out.println("ELigible for driving licence");
     }
     else
	{
	  System.out.println("NOt Eligible for driving licence");
	}
   }
}
    
     