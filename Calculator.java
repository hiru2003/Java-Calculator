import java.util.Scanner; //scanner is a java class used for read user input from the keyboard
public class Calculator{ //if class is public, class name is need to be same as file name
	public static void main(String[] args){ //this is the entrypoint of every java programme. JVM start execution from here.
		Scanner input = new Scanner(System.in);
		
		System.out.println("Calculator");
	    System.out.println("");
		System.out.println("Choose Operation: + - * /");
		System.out.print("Enter operator: ");
        char operator = input.next().charAt(0);
		
		System.out.print("Enter firts number: ");
		double num1 = input.nextDouble();
		
		System.out.print("Enter second number: ");
		double num2 = input.nextDouble();
		
		double result;
		
		switch (operator) {
			case '+':
			    result = num1 + num2;
				break;
			case '-':
			    result = num1 - num2;
				 break;
			case '*':
                result = num1 * num2;
				break;
            case '/':
			if(num2 != 0) {
			result = num1 / num2;
			} else {
				System.out.println("Cant devide by 0!");
				return;
			}
                break;				
			default:
			    System.out.println("Invalid Operator");
				return;
		}
		
		System.out.println("Result is: " + result);
		
		input.close();
	 
	}
}