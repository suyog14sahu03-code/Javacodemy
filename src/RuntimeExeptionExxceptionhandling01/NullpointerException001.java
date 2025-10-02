package RuntimeExeptionExxceptionhandling01;

public class NullpointerException001 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		String s1=null;
		System.out.println(s1.toUpperCase());
		}
		catch(NullPointerException p) {
			System.out.println("i am ");
		}
	}

}
