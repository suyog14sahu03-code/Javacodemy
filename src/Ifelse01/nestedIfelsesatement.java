package Ifelse01;

public class nestedIfelsesatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age=43,weight=55;
		if(age>=18&&weight>=50) 
			if(age<=18)
				if(weight<=50) {
					System.out.println("you can donate");
				}
		
				else {
					System.out.println("you can not donate");
				}
			else {
				System.out.println("you can not the blood due to under age");
			}
		else {
			System.out.println("yes");
		}

	}

}
