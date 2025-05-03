package oopsConcept;

public class QA2 extends QA1
{
	
	int x = 100;  //global
	
	

	public void printX()
	{
		final int x = 200;  //local
		//x=300;
		System.out.println(x); //200  500
		System.out.println(this.x);  //100
		
		System.out.println(super.x);
		
		super.sum(20, 30);
		
	}
	
	
	public void sum(int a, int b)
	{
		int c = a*a+b*b;
		System.out.println("sum of two numbers: " + c);
		
	}

	public void subs(int a, int b)
	{
		int c = a-b;
		System.out.println("substrcation of two numbers: " + c);
		
	}
	
	public static void main(String[] args) 
	{
		QA2 q2 = new QA2();
		q2.subs(20, 30);

		q2.sum(20, 30);
		q2.qa1im();
		
		q2.printX();
		
		DemoStatic.printval();
		
	}


	
	public void qa1im() {
	
		System.out.println("this method is from QA1I");
		
	}

}
