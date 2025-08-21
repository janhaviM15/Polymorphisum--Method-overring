package Polymorphisum;

class Parent11
{
	void addition()
	{
		int a = 89;
		int b = 21;
		int sum  = a+b;
		System.out.println("Addition of 2 integer no is:" +sum);
		
	}
}

public class MethodOverriding  
{
	void addition()
	{
		int a  = 23;
		int b = 67;
		int sum = a+b;
		System.out.println("Addition of 2 integer no is:" +sum);
		
	}

	public static void main(String[] args) 
	{
		MethodOverriding obj = new MethodOverriding();
		obj.addition();
	}

}
