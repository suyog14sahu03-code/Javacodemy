package Finallykeyword01;

public class Finallytcatchblockright {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a=10;
			int b=0;
			int c=a/b;
			System.out.println("i am wrong");
		}
		catch (ArithmeticException k) {
			System.out.println("i am right");
		}
		finally {
			System.out.println("i am also right");
		}

	}

}
