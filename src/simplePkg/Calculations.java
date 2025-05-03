package simplePkg;

public class Calculations 
{

	public Calculations()
	{
		System.out.println("this is a constructor");
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("This is sum method " + c);
		
	}
	
	
	public Calculations(int a, int b)
	{
		int c = a+b;
		System.out.println("addition of two numbers: " + c);
		
	}
	
	public String sum()
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		//float d = 20.5f;
		
		String name = "java";
		
		System.out.println("This is sum method " + c);
		return name;
		
	}
	
	
	public int addition(int a, int b)
	{
		int c = a+b;
		System.out.println("addition of two numbers: " + c);
		return c;
	}
	
	//30+40+50
	//int x = 30+40
	//x+50
	
	public static void main(String[] args) 
	{
	
		Calculations cal1 = new Calculations(30, 40);
		Calculations cal2 = new Calculations();
		
		//Calculations cal2 = new Calculations(30,40);  //constructor will be automatically called when we create object of the class
		
		
		cal1.sum();
		
	//	int x= cal.addition(30, 40);
		//cal.addition(x, 50);
		
		cal1.addition(40, 50);
		
	}
	
}
