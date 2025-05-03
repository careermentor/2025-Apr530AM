package secondPkg;

import simplePkg.FirstJavaProgram;

public class SecondProgram 
{

	public static void main(String[] args) 
	{
	
		
		int a=10;
		float b=10.5f;
		char c = 'X';
		String d = "Java";
		boolean e = true;
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		
		
		FirstJavaProgram abc = new FirstJavaProgram();
		abc.printval();

	}

}
