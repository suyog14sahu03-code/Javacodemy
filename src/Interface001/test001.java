package Interface001;

public class test001 implements T1,T2{

	

	@Override
	public void b1() {
		System.out.println("i am b1");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void b2() {
		System.out.println("i am b2");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void a1() {
		System.out.println("i am a1");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void a2() {
		System.out.println("i am a2 ");
		// TODO Auto-generated method stub
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test001 op=new test001();
		op.a1();
		op.a2();
		op.b1();
		op.b2();

	}  

}
