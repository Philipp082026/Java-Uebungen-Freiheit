package uebungen.vererbung;

public class TestklasseFahrzeug {

	public static void main(String[] args) {
		
		Fahrzeug f1 = new Fahrzeug("VW", 120);
		f1.print();
		
		PKW pkw1 = new PKW("VW", 120, 5);
		pkw1.print();
		
		LKW lkw1 = new LKW("VW", 120, 50);
		lkw1.print();
		
		System.out.println();
		
		Fahrzeug[] typ = new Fahrzeug[3];
		typ[0] = new Fahrzeug("Honda", 150);
		typ[1] = new PKW("Renault", 140, 5);
		typ[2] = new LKW("Mercedes", 115, 40);
		
		System.out.println(typ[0].fahrzeugTyp());
		System.out.println(typ[1].fahrzeugTyp());
		System.out.println(typ[2].fahrzeugTyp());
	}

}
