package RuntimeExeptionExxceptionhandling01;

public class Arrayoutofboundexceptio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		int a[]=new int [3];
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		System.out.println(a[1]);
//		System.out.println(a[3]);
		}
		catch (ArrayIndexOutOfBoundsException j) {
			System.out.println("i am right");
		}

	}

}
