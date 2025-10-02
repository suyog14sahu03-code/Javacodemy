package thiskeyword01;

public class E {
	public void abc() {
		this.abc(12, 'k');
		System.out.println("i am abc no p");
	}
	public void abc(int a) {
		this.abc();
		System.out.println("i am abc pa");
	}
	public static void abc(int b,char t) {
		System.out.println("i am sta");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		E iu=new E();
		iu.abc(3);

	}

}
