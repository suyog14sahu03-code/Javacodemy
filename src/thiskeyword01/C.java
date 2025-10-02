package thiskeyword01;

public class C {
	int a;
	C(int a){
		this.a=a;
		System.out.println(a);
	}
	void abc() {
		System.out.println(a);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C y=new C(3);
		y.abc();

	}

}
