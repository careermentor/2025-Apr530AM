package simplePkg;

import secondPkg.SecondProgram;

public class FirstJavaProgram 
{

	int a=10;  //global variable
	
	float b=10.5f;
	char c = 'X';
	String d = "Java";
	boolean e = true;
	
	String y = "Selenium";
	
	 public void printval()
	{
		final int a = 10;  //constant
		 //a=20;
		 
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		//System.out.println(learn);
		
	}
	
	 public void details()
	{
		String learn = "Automation";  //local variable
		System.out.println(learn);
		
		System.out.println(a);
		
	}
	
	
	public static void main(String[] args) 
	{
		FirstJavaProgram fjp = new FirstJavaProgram(); //object of the class
		
		
		fjp.printval();
		
		System.out.println(fjp.y);
		
		SecondProgram sp = new SecondProgram();
		sp.main(args);
		
	}
	
	
}
