package Methods;

public class Static_Local_Samen {
	
	static int x ;
	
	public static void m1 (int x) {
		//int y=500;
		Static_Local_Samen.x=x;
		
		System.out.println("local variable in static " +x);
		System.out.println("static variable in static method "+Static_Local_Samen.x);
	}
       public static void main(String[] args) 
        {
    	   System.out.println(x);

		   Static_Local_Samen.m1(25);
		
		  System.out.println(x);
     }	
}
