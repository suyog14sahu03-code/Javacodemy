package RuntimeExeptionExxceptionhandling01;

public class NumberformetException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		String s1=null;
		String s2=null;
		System.out.println(s1+s2);
		int A=Integer.parseInt(s1);
		int B=Integer.parseInt(s2);
		}
		catch (NumberFormatException F) {
			String s1="10";
			String s2="30";
			System.out.println(s1+s2);
			int G=Integer.parseInt(s1);
			int H=Integer.parseInt(s2);
			System.out.println(G+H);
			
		}
	}
}
