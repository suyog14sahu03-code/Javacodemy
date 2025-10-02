package thiskeyword01;

public class F {
	F(){
		this(12);
		System.out.println("i am no ag");
	}
	F(int a){
		System.out.println(a);
		System.out.println("i am a");
	}
	F(char p){
		this();
		System.out.println("i am c");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		F yi=new F('o');

	}

}
