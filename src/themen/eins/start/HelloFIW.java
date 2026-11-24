package themen.eins.start;

public class HelloFIW {

	public static void main(String[] args) {
		
		System.out.println("HelloFIW !");
		System.out.println("Hello FIW!");
		System.out.println();
		System.out.println("Hello FIW!");
		System.out.println();
		System.out.println("Hello FIW!");
		System.out.println();
		
		// Doppelte Bedeutung von "+"
		int summand1 = 3;
		int summand2 = 4;
		System.out.println(summand1 + " + " + summand2 + " = " + (summand1 + summand2)); // ohne Klammer erhält man ein anderes Ergebnis
		System.out.println();
		System.out.println(Integer.SIZE);
		System.out.println(Character.BYTES);
		System.out.println(Double.MAX_VALUE);
		System.out.println(Double.MAX_EXPONENT);
	}
}
