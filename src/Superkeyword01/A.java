package Superkeyword01;

public class A 
    {
		int a=100;
	}
 class B extends A
{
	void b() {
		int a=200;
		System.out.println(super.a);
		System.out.println(a);
	}
}
class test {
	public static void main (String []args) {
		B obj = new B();
		obj.b();
	}
}
