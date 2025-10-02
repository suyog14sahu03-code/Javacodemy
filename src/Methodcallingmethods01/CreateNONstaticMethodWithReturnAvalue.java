package Methodcallingmethods01;

public class CreateNONstaticMethodWithReturnAvalue {
	public void abc() {	}
	
	public byte pqr(byte b) {
		return b;
	} 
	public int abcd () {
		int a=10;
		int b=2;
		int c=a+b;
		return c;
	}
	public char hfc (char d) {
		return d;
	}

	public static void main(String[] args, byte b) {
		// TODO Auto-generated method stub
		CreateNONstaticMethodWithReturnAvalue ps = new CreateNONstaticMethodWithReturnAvalue();
		int c = ps.abcd();
		System.out.println(c);
//		System.out.println(ps.hfc('j'));
		

	}

}
