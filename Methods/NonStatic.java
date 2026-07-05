package Methods;

public class NonStatic {

	/*
	 * when there is no static keyword in the declaration of method is identify
	 * instance or non static method
	 * 
	 * rule 1 - when we want to call the non-static method, we will required to
	 * create object of the class
	 */

	// Non static method or instance method

	// syntax

	public void m1() {
		System.out.println("running non static method");
	}

	public static void main(String[] args) {

		System.out.println("main method starts");
		
		NonStatic obj1 = new NonStatic(); // calling non static-method
		obj1.m1(); // object name.methodName

		System.out.println("end of main method");
	}

}
