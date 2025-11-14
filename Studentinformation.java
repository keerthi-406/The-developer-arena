import java.util.Scanner;
class Studentinformation
{
  public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		String[] name=new String[100];
		String[] grade=new String[100];
		int[] age=new int[100];
		int count=0;
		while (true)
		{
		  System.out.println();
		  System.out.println("Choose one: \n1. Add a student\t 2. Display details\t 3.Exit");
		  System.out.println("Enter your choice: ");
		  int choice=sc.nextInt();
		  if(choice==1)
			 {
				 System.out.println("Name: ");
				 name[count]=sc.next();
				 System.out.println("Grade: ");
				 grade[count]=sc.next();
				 System.out.println("age: ");
				 age[count]=sc.nextInt();
				 System.out.println("You are successfully added!");
				 count++;
			}
			 else if(choice==2)
			 {
				 if(count==0)
				 {
					 System.out.println("No students are added");
				 }
				 else
				{
				 System.out.println("\n-------------------------------------------");
				 System.out.println("Name\t age\t Grade");
				 System.out.println("\n-------------------------------------------");
				 for(int i=0;i<count;i++)
				 {
					 
					 System.out.println(name[i]+"\t"+age[i]+"\t"+grade[i]);
				 }
				}
			 }
			 else if(choice==3)
			 {
				 System.out.println("You are exited");
				 break;
			 }
			 else
			 {
				 System.out.println("Invalid input");
			 }

		}
		System.out.println();
		sc.close();
		
		// TODO Auto-generated method stub

	}
   }