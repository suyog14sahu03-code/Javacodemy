package javaArrayList001;

import java.util.ArrayList;

public class characterarraylist001 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <Character> ui=new ArrayList <>();
		ui.add('s');
		ui.add('u');
		ui.add('y');
		ui.add('o');
		ui.add('g');
		System.out.println(ui.get(3));
		char y=ui.get(2);
		System.out.println(y);
		System.out.println(ui.size());
		ui.remove(2);
		System.out.println(ui.size());
		System.out.println(ui.get(2));
		System.out.println(ui.contains('h'));
		ui.clear();
		System.out.println(ui.size());
	}

}
