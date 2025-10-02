package Throw01;

public class test01 {
	public static void abc(int age) {
		if(age<18) {
			throw new ArithmeticException("not to vate");
//			System.out.println("i am right");
		}
		else {
			System.out.println("ia to vote");}
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		abc(12);
		System.out.println("rest & net time");
		

	}

}
