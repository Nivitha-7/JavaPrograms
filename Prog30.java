package Basic;

public class Program30 {
public static void main(String args[])
{
	int number=23;
	if(number<=1)
		System.out.println("not a prime number");
	boolean isPrime=true;
	for(int i=2;i<number;i++)
	{
		if(number%i==0)
		{
			isPrime=false;
			break;
		}
		
	}
	
	
if(isPrime)	
{
	System.out.println("it is a prime number");
}

else
  {
	System.out.println("not a prime number");
  }
  }
}
