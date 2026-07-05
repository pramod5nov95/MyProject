package Methods;

public class NonStatic_AcssessStaticVar {

	// 4. We can use static variable directly into non-static method
	static int x = 35;
	static int y = 50;

	public void m1() {
		//int x = 25;

		System.out.println(x); // local variable

		System.out.println(NonStatic_AcssessStaticVar.x);// static variable
		System.out.println(this.x);
		/*
		 * also we can access static variable through this keyword but in non-static
		 * method but java do not recommend it bez static variable is class level
		 */

		System.out.println(y); //

	}

	public static void main(String[] args) {
		NonStatic_AcssessStaticVar obj = new NonStatic_AcssessStaticVar();
		obj.m1();
	}
}
