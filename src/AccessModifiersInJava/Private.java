package AccessModifiersInJava;

public class Private {
	private int a = 100;
	
	private void abc() {
		System.out.println("i am abc method ");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Private ab = new Private();
		ab.abc();
	
		System.out.println(ab.a);
//		Default class ko dusri class me access kra 
		Default S = new Default();
		S.pqr();
		System.out.println(S.a);
		
		//protected class ko dusri class me access kra 
		Protected r =  new Protected();
		r.qr();
		System.out.println(r.a);
		
		//protected class ko dusri class me access kra 
		Public t = new Public ();
		t.pw();
		System.out.println(t.c);

	}

}
