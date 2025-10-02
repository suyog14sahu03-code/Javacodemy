package operators001;

public class LogicalOperators01 {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=6;
		int c=5;
		System.out.println((a>b)&&(b<c)); //F ((10>2)&&(2<5))
		System.out.println((a<b)||(b<c)); //T   (10<2)&&(2>5))
		System.out.println(!(a<b)); //T     (!(10<2))
		System.out.println(!(b<a)); //F   (!(2<10))
		System.out.println(!(a>b)&&(b>c)); //F   (!(10>2)&&(2>5))

	}

}
