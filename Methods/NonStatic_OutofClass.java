package Methods;

public class NonStatic_OutofClass {

	/*
	 * 2. when we want to access the non-static method outside the class. then by
	 * creating object of class we can access the methods and variables of that
	 * class
	 */

	public static void main(String[] args) {
		NonStatic obj2 = new NonStatic();

		obj2.m1();
	}
}
