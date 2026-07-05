package Methods;

public class Loc2Static_Para {
	/*
	 * non static variable (instance) inside static method is not recommended to
	 * use. if want to use we need to create object inside the method
	 */

	// passing local variable value to static variable by using parameter

	static int x;

	public static void m1(int x) {

		Loc2Static_Para.x = x;

		System.out.println(Loc2Static_Para.x);

	}

	public static void main(String[] args) {

		Loc2Static_Para.m1(20);// standerd practice
	}
}
