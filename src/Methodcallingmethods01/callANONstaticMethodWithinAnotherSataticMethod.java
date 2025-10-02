package Methodcallingmethods01;

public class callANONstaticMethodWithinAnotherSataticMethod {
//	not static method with return a value
	public  int a() {
		int b=20;
		int c=50;
		int d=b+c;
		return d;
	}
//	not static method with non-return a value/
	public void abc() {
		System.out.println("i am abc");
		callANONstaticMethodWithinAnotherSataticMethod j = new callANONstaticMethodWithinAnotherSataticMethod();
		int p =j.a();
		System.out.println(p);
		
	}
//	 static method with return a value
	public static int b() {
		int t=30;
		int y=60;
		int f=t-y;
		return f;
	}
//	 static method with non-return a value
	public static void pqr() {
		System.out.println("i am pqr");
//		int h =b();
//		System.out.println(h);
//		callANONstaticMethodWithinAnotherSataticMethod j = new callANONstaticMethodWithinAnotherSataticMethod();
//		int o =j.a();
//		System.out.println(o);
		
	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		callANONstaticMethodWithinAnotherSataticMethod j = new callANONstaticMethodWithinAnotherSataticMethod();
		j.abc();
	}

}
