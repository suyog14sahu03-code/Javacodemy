package Methodcallingmethods01;

public class CreatestaticMethodWithOutReturnAvalue {
	public static int sdf() {
		int f=30;
		int o=40;
		int i=o+f;
		
		return i;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		CreatestaticMethodWithOutReturnAvalue j = new CreatestaticMethodWithOutReturnAvalue();
//		j.sdf();
		int a = sdf();
		System.out.println(a);
		

	}

}
