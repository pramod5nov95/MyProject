package Methods;

public class Static_With_Para {
	// static method with parameter
	public static void m1(int x, int y) {
		System.out.println("running static method with parameter");
		System.out.println(x + y);
	}

	public static void main(String[] args) {
		Static_With_Para.m1(5, 8);// in same class we can call directly in case of static method

	}

}
