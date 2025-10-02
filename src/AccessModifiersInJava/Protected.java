package AccessModifiersInJava;

public class Protected {
	protected int a = 40;
	protected void qr() {
		System.out.println("i am qr method ");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Protected P = new Protected();
		P.qr();
		System.out.println(P.a);
		

	}

}
