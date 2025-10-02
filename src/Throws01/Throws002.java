package Throws01;

public class Throws002 {
	public static void pqr(int age) {
		if (age<18) {
			System.out.println("i am not able to ");
		}
		else {
			System.out.println("i am able");
		}
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Thread.sleep(1000);
		pqr(25);
	}

}
