package Basic;

public class Program29 {
public static void main(String args[])
{
	int sum=0;
	int number=2004;
	int temp=number;
	while(temp!=0)
	{
		int digit=temp%10;
		sum=sum+digit;
		temp=temp/10;
		
	}
	System.out.println(sum);
}
}
