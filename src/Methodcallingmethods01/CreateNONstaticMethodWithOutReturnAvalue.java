package Methodcallingmethods01;

public class CreateNONstaticMethodWithOutReturnAvalue {
	public void avc() {
		int p=2;
		int c=3;
		int v=4;
		int d=p-c;
		int g=v+p;
		System.out.println(g);
		System.out.println(d);
		System.out.println(v);
		System.out.println(c);
		System.out.println(p);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CreateNONstaticMethodWithOutReturnAvalue h = new CreateNONstaticMethodWithOutReturnAvalue();
		h.avc();
		
	}

}
