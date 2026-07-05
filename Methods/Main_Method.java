
package Methods;

public class Main_Method {

	/*
	 * The main() is the starting point for JVM to start execution of a java
	 * programs the order of execution is top to down & left to right method is
	 * collection of action or behavior
	 * 
	 * Method is collection of instruction through which we perform certain task or
	 * operation through methods we achieve reusability and optimization of codes we
	 * right method once and use it many times -->easy modification and readability
	 * of code
	 */

	// public static void main(String... args)
	// public static void main(String[] args)
	public static void main(String args [])

	/*
	 * we use public keyword before main method so that jvm can identify execution
	 * point of the program we cannot make main() method as protected, private or
	 * default --> if we do so it will not visible to jvm
	 */
	{
		int a, b;
		a = 25; // set of instructions
		b = 100;
		System.out.println(a + b); // performing operation
		System.out.println("hi this is my first program and soon i do more");
		NonStatic_Para.m1(2,5,"see");
	}
}
