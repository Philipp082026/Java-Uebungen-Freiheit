package uebungen.vererbung;

public class PKW extends Fahrzeug {
	
	// Objektvariablen werden von der Klasse Fahrzeug geerbt
	private int anzahlSitze;	// zusätzliche Objektvariable
	
	public PKW(String marke, int geschwindigkeit, int anzahlSitze) {
		
		super(marke, geschwindigkeit); 	// Aufruf des Konstruktors der Klasse Fahrzeug
		this.anzahlSitze = anzahlSitze;
	}
	
	@Override
	public void print() {
		System.out.printf("Der PKW der Marke %s hat %d Sitze und fährt mit einer Geschwindigkeit von %d km/h.%n", this.marke, this.anzahlSitze, this.geschwindigkeit);
	}
	@Override
	public String fahrzeugTyp() {
		return "PKW";
	}
}
