package Basic;
import java.util.*;
public class Progarm20 {
public static void main(String args[])
{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter first number");
	double num1=sc.nextDouble();
	System.out.println("Enter Second number");
	double num2=sc.nextDouble();
	System.out.println("Enter Operator");
	char op=sc.next().charAt(0);
	double result;
	switch(op)
	{
	case '+':
		result=num1+num2;
		System.out.println(result);
		break;
	case '-':
		result=num1-num2;
		System.out.println(result);
		break;
	case '*':
		result=num1*num2;
		System.out.println(result);
		break;
	case '/':
		result=num1/num2;
		System.out.println(result);
		break;
	case '%':
		result=num1%num2;
		System.out.println(result);
		break;
		default:
			System.out.println("Enter a valid operator");
	}

}
}
