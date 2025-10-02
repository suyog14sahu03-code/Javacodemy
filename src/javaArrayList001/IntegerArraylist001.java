package javaArrayList001;

import java.util.ArrayList;

public class IntegerArraylist001 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <Integer> ss = new ArrayList<>();
//		add elment to arraylist 
		ss.add(100);
		ss.add(200);
		ss.add(300);
		ss.add(400);
		ss.add(500);
//		return print an array element 
		System.out.println(ss.get(3));
		
		int ab =ss.get(4);
		System.out.println(ab);
		System.out.println(ss.size());
//		remove krne k liye method
		ss.remove(2);
		System.out.println(ss.size());
		System.out.println(ss.get(2));
//		aad method 
		ss.add(600);
		System.out.println(ss.size());
//		availbe haii kya method
		System.out.println(ss.contains(000));
//		2nd method check krne k liye availble hai kya
		boolean tr = ss.contains(700);
		System.out.println(tr);
//		aal daata remove method 
		ss.clear();
		System.out.println(ss.size());

	}

}
