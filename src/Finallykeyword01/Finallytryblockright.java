package Finallykeyword01;

import RuntimeExeptionExxceptionhandling01.AirthmeticException;

public class Finallytryblockright {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a=10;
			int b=2;
			int c=b/a;
			System.out.println("right");
		}
		catch (ArithmeticException  l) {
			System.out.println("i am right");
		}
		finally {
			System.out.println("i am also right");
		}

	}

}
