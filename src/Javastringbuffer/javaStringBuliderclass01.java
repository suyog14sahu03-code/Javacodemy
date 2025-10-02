package Javastringbuffer;

public class javaStringBuliderclass01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuilder s2 = new StringBuilder("hello");
//		1--
		s2.append("java");
		System.out.println(s2);
//		2--
//		s2.insert(2, "suyog");
//		System.out.println(s2);
//		3--
//		s2.replace(2, 4, "sahu");
//		System.out.println(s2);
//		4--
//		s2.delete(1, 4);
//		System.out.println(s2);5--
		
		s2.reverse();
		System.out.println(s2);
	}

}
