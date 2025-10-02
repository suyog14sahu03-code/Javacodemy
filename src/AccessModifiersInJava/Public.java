package AccessModifiersInJava;

public class Public {
	public int c = 2000;
	public void pw() {
		System.out.println("i am pw ");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Public b = new Public ();
		b.pw();
		System.out.println(b.c);

	}

}
