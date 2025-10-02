package Hierarchicalinheritance001;

public class C extends A{
	public void Cc() {
		System.out.println("i am C");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C h=new C();
		h.Cc();
		h.Aa();

	}

}
