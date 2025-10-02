package RuntimeExeptionExxceptionhandling01;

public class StringoutofboundsException01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		String i ="suyog";
		System.out.println(i.charAt(9));
		}
		catch (StringIndexOutOfBoundsException l) {
			System.out.println("i am new");
		}
	}

}
