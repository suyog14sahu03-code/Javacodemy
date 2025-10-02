package Polymorphism01;

public class Methodoverloding01 {
	public static void abc(int a,int b) {
		System.out.println("i");
		System.out.println(a);
	}
	public void pqr(char a,String b) {
		System.out.println("L");
	}
	public void abcd(float u,boolean y) {
		System.out.println("u");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Methodoverloding01 bf = new Methodoverloding01();
		abc(3, 5);
		bf.pqr('c', "sy@");
		bf.abcd(7.6f, true);

	}

}
