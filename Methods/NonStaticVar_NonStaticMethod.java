package Methods;

public class NonStaticVar_NonStaticMethod {
	
	 int y = 10;
	
	public void m1()
	{
		int y=600;
		System.out.println(this.y); 
		                           
	//access non-static (instance) variable in non static method directly
		System.out.println(y);
	}
	
	public static void main(String[] args)
	{
		NonStaticVar_NonStaticMethod obj = new NonStaticVar_NonStaticMethod ();
	obj.m1();
	
	
	}
	
}
