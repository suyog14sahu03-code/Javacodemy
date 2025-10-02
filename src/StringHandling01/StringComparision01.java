package StringHandling01;

public class StringComparision01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "suyog";
		String s2 = "Sahu";
		String s3 = "suyrati";
		System.out.println(s1==s2);
		System.out.println(s1==s3);
		System.out.println(s2==s3);
		System.out.println(s1!=s2);
		System.out.println(s1.equals(s3));
		System.out.println(s1.compareTo(s3));
		System.out.println(s1.concat(s3));
		System.out.println(s1.charAt(4));
		System.out.println(s1.equalsIgnoreCase(s3));
		System.out.println(s1.toUpperCase());
		System.out.println(s2.toLowerCase());
		System.out.println(s1.trim());
		System.out.println(s1.substring(1,4));
		System.out.println(s1.endsWith("sahu"));
		System.out.println(s1.length());

	}

}
