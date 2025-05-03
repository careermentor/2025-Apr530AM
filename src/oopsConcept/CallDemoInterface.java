package oopsConcept;

public class CallDemoInterface implements DemoInterface
{

	
	public void meth2() {
	System.out.println("this is method2");	
		
	}

	
	public void meth3() {
		System.out.println("this is method3");
		
	}

	public static void main(String[] args) {
		CallDemoInterface cdi = new CallDemoInterface();
		cdi.meth2();
		cdi.meth3();
	}
	
}
