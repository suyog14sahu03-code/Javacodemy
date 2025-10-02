package thiskeyword01;

public class D {
	D(){
		System.out.println("i am no a");
	}
	D(int a){
		this();
		System.out.println("i am a");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D hj=new D(12);
		System.out.println(hj);
		

	}

}
