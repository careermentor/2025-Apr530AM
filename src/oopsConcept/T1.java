package oopsConcept;

public class T1 extends DemoAbsClass
{

	
	public void password(String pass) 
	{
	
		System.out.println("this is my password");
	}

	public static void main(String[] args) {
		
		T1 t1 = new T1();
		t1.username();
		t1.password("pass123");
	}

	
	public void meth2()
	{
		System.out.println("this is test method");
		
	}
	
}
