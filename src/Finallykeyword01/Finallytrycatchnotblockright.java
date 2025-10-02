package Finallykeyword01;

public class Finallytrycatchnotblockright {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a =10;
			int b=0;
			int c=a/b;
			System.out.println("i am wrong1");
		}
		catch (ArithmeticException h) {
			int a =20;
			int b=0;
			int c=a/b;
			System.out.println(c);
			System.out.println("i am wrong2");
		}
		finally {
			System.out.println("i am also right");
		}

	}

}
