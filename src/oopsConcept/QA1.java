package oopsConcept;

public class QA1
{
	
	int x = 500;
	
	public QA1()
	{
		System.out.println("this is consctructor of QA1");
	}
	
	
	public void sum(int a, int b)
	{
		int c = a+b;
		System.out.println("sum of two numbers: " + c);
		
	}
	
	public void sum(int a, float b)
	{
		float c = a+b;
		System.out.println("sum of two numbers: " + c);
		
	}
	
	public void sum(int a, int b, int c)
	{
		int d = a+b+c;
		System.out.println("sum of three numbers: " + d);
		
	}
	
	public static void main(String[] args) 
	{
		QA1 q1 = new QA1();
		q1.sum(20, 30);
		q1.sum(20, 30.5f);
		q1.sum(20, 30, 40);
		

		DemoEncapsulation de = new DemoEncapsulation();
		System.out.println(de.getName());
		
	}

}
