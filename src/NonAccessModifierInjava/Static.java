package NonAccessModifierInjava;

public class Static extends final001 {
	int a = 1000;
static int b = 3000;
void sbcn () {
	System.out.println("i am sbcn");
	System.out.println(a);
}
static void wer() {
	 System.out.println("a b c d");
	 System.out.println();
}

public static void main(String[] args) {
	// TODO Auto-generated method stub
	int w = 100;
	System.out.println(w);
	//static method ko dayrect call kr sakte hai class name se
	Static.wer();
	//non-static method ko class name or object creacte kr k call krna hoga
	
	
	
//	static variable ko ko mein method me use nhi kr skate hai 
//	static int r = 3;
//	System.out.println(r);


	}

}
