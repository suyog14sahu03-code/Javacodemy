package Arraysingaldimenation;

public class Multidiamentionarray01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ab[][] = new int [3][2];
//		ab[0][0]=10;
//		ab[0][1]=20;
//		ab[1][0]=30;
//		ab[1][1]=40;
//		ab[2][0]=50;
//		ab[2][1]=60;
//		System.out.println(ab[0][0]);
//		System.out.println(ab[0][1]);
//		System.out.println(ab[1][0]);
//		System.out.println(ab[1][1]);
//		System.out.println(ab[2][0]);
//		System.out.println(ab[2][1]);
//		with out index 
//		int cd[][]={{10,20},{30,10},{1,0}};
//		System.out.println(cd[0][0]);
//		System.out.println(cd[0][1]);
//		System.out.println(cd[1][0]);
//		System.out.println(cd[1][1]);
//		System.out.println(cd[2][0]);
//		System.out.println(cd[2][1]);
//		for for loop
//		int w[][]=new int [3][2];
//		w[0][0]=10;
//		w[0][1]=20;
//		w[1][0]=30;
//		w[1][1]=40;
//		w[2][0]=50;
//		w[2][1]=60;
//		for (int i=0;i<3;i++){
//			for(int j=0;j<2;j++) {
//				System.out.println(w[i][j]+" ");
//			}
//			System.out.println("");
//		}
//		for for loop non idex value
		int e[][]= {{10,20},{30,40},{50,60},{70,80}};
		for (int i=0;i<4;i++) {
			for (int j=0;j<2;j++) {
				System.out.println(e[i][j]+" ");
				System.out.println();
			}
		}

	}

}
