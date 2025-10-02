package thiskeyword01;

public class A {
	int a;
	A(int a){
		a=a;
		System.out.println(a);
	}
	void abc() {
		System.out.println(a);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A h = new A(3);
//		System.out.println(h);
		h.abc();
		

	}

}
