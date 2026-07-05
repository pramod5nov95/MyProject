package Methods;

public class Regular_static {
	
	// 1. calling static method within the same class
	
	public static void m1 () 
	{
		System.out.println("static method start");
	}

	public static void main(String[] args)
    {
		System.out.println("main method start");   //see flow of operations
		
		m1(); /*we can call directly by method name in same class
		          but in different classes we call it through ClassName.MethodName this is also standard practices */
		
		System.out.println("end main method");
	}
	
	
}
