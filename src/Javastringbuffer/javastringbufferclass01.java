package Javastringbuffer;

public class javastringbufferclass01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = new String ("manual");
		System.out.println(s);
//		String y=s.concat("testing");
//		System.out.println(y);
//		1--stringbuffer appaend method 
		StringBuffer s1=new StringBuffer("suyogsahu");
		System.out.println(s1);
		s1.append("testing1");
		System.out.println(s1);
//		2--stringbuffer  insert add krne hoto 
//		s1.insert(2,"abc");
//		System.out.println(s1);
//		3---
		s1.replace(2, 6,"abcd" );
		System.out.println(s1);
//		4--
//		s1.delete(3, 4);
//		System.out.println(s1);
////		5--
//		s1.reverse();
//		System.out.println(s1);
	}

}
