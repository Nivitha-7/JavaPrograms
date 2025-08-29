package Basic;

public class Program25 {
public static void main(String args[])
{
	int n=10;
	int sum=0;
	for(int i=1;i<=n;i++)
	{
		if(i%2==0)
		{
			
			sum=sum+i;
			
		}
	}
	System.out.println("the sum of n even natural numbers is: "+ sum);
}

}
