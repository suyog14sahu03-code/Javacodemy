package Typecasting;

public class typecasting01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		integer to byte
		int a=10;
		byte b=(byte)a;
		System.out.println(b);
//		byte to integer 
		byte ab=1;
		int c=ab;
		System.out.println(c);
//		float to int
		float w=1.23f;
		int e=(int)w;
		System.out.println(e);
//		int to float 
		int yr=20;
		float re=yr;
		System.out.println(re);
//		int to double
		int tr=40;
		double uy=tr;
		System.out.println(uy);
//		double to int 
		double ew=1.2;
		int cv=(int)ew;
		System.out.println(cv);
//		int to short 
		int p=30;
		short tf=(short)p;
		System.out.println(tf);
//		short to int 
		short qp=2273;
		int tw=qp;
		System.out.println(qp);
//		int to long
		int yut=40;
		long aw=yut;
		System.out.println(aw);
//		long to int 
		long yz=20;
		int gcv=(int)yz;
		System.out.println(gcv);
		
//		String
//		string to int 
		String s1="10";
		String s2="20";
		System.out.println(s1+s2);
		int tt=Integer.parseInt(s1);
		System.out.println(tt);
//		String to byte
		String a1="20";
		String a2="30";
		System.out.println(a1+a2);
		byte ws=Byte.parseByte(a1);
		byte i=Byte.parseByte(a2);
		System.out.println(ws+i);
//		string to short 
		String ttt="1";
		String rr="2";
		System.out.println(ttt+rr);
		short yy=Short.parseShort(ttt);
		short ii=Short.parseShort(rr);
		System.out.println(yy+ii);
//		string long 
		String qa="12";
		String aq="13";
		System.out.println(qa+aq);
		long uio=Long.parseLong(qa);
		long de=Long.parseLong(aq);
		System.out.println(uio+de);
//		string float
		String pl="80";
		String ok="60";
		System.out.println(pl+ok);
		float vc=Float.parseFloat(pl);
		float lm=Float.parseFloat(ok);
		System.out.println(vc+lm);
//		string double 
		String bn="50";
		String x="2";
		System.out.println(bn+x);
		double z=Double.parseDouble(bn);
		double mm=Double.parseDouble(x);
		System.out.println(z+mm);
		
		
	}

}
