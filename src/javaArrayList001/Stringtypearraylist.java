package javaArrayList001;

import java.util.ArrayList;

public class Stringtypearraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <String> oi=new ArrayList<>();
		oi.add("susyon");
		oi.add("sahuu");
		oi.add("susu");
		System.out.println(oi.size());
		String yh =oi.get(0);
		System.out.println(yh);
		System.out.println(oi.get(0));
		System.out.println(oi.remove(1));
		System.out.println(oi.get(1));
		System.out.println(oi.contains("susa"));
		oi.clear();
		System.out.println(oi.size());
		

	}

}
