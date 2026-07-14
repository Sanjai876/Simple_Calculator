package calc;
import java.util.*;
public class calculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 
		 
		 System.out.println("------------Basic Calculator-------------");
		 
		 int operation=0;
		 do {
			
			 
			 System.out.println(" 1.Addition\n 2.Subtraction\n 3.Multiplication\n 4.division\n 5.exit");
			 operation=sc.nextInt();
			 System.out.println("Enter the Operation:\n");
			 switch(operation) {
			  
			 case 1:
				 System.out.println("Enter number 1:");
				 int a=sc.nextInt();
				 System.out.println("Enter number 2:");
				 int b=sc.nextInt();
				 System.out.println("Result: "+(a+b));
				 break;
			 case 2:
				 System.out.println("Enter number 1:");
				 a=sc.nextInt();
				  System.out.println("Enter number 2:");
				 b=sc.nextInt();
				 System.out.println("Result: "+(a-b));
				 break;
			 case 3:
				 System.out.println("Enter number 1:");
				 a=sc.nextInt();
				 System.out.println("Enter number 2:");
				  b=sc.nextInt();
				 System.out.println("Result: "+(a*b));
				 break;
			 case 4:
				 System.out.println("Enter number 1:");
				 a=sc.nextInt();
				 System.out.println("Enter number 2:");
				  b=sc.nextInt();
				 System.out.println("Result: "+(a/b));
				 break;
			 case 5:
				 System.exit(0);
				 break;
			 }
		 
	 }while(operation!=5);
		

	}

}
