package Hierarchicalinheritance001;

public class B extends A{
	public void Bb() {
		System.out.println("i am B");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B ss=new B();
		ss.Aa();
		ss.Bb();

	}

}
