package RuntimeExeptionExxceptionhandling01;

public class AirthmeticException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		int a=25;
		int b=0;
		int c=a/b;
		System.out.println(c);
		}
		catch (ArithmeticException d){
			int a=10;
			int b=1;
			int c=a/b;
			System.out.println(c);
			System.out.println("i am right");
		}
	}

}
