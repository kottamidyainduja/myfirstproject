import java.util.*;
class StrongNumber
{
public static void main(String args[]) {
int n,r;
Scanner sc = new Scanner(System.in);
System.out.println("Enter a Number:");
n=sc.nextInt();
int org = n;
int sum = 0;
while(n>0)
{
	int fact=1;
	r=n%10;
	for(int i=1;i<=r;i++)
	{
	 fact=fact*i;
	}
	sum = sum+fact;	
	n=n/10;
}
if (sum==org)
{
System.out.println("It is a Strong Number");
}
else 
{
System.out.println("It is not a Strong Number");
}
}
}
