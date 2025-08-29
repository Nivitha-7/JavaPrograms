package Basic;

public class Program28 {
public static void main(String args[])
{
	int count=0;
	int number=1234567890;
	int temp=number;
	while(temp!=0)
	{
		temp=temp/10;
		count++;
	}
	System.out.println(count);
}
}
