package uebungen.vererbung;

public class LKW extends Fahrzeug {
	
	// Objektvariablen werden von der Klasse Fahrzeug geerbt
	private double nutzlastTonnen; 	// zusätzliche Objektvariable
	
	public LKW(String marke, int geschwindigkeit, double nutzlastTonnen) {
		
		super(marke, geschwindigkeit);	// Aufruf des Konstruktors der Klasse Fahrzeug
		this.nutzlastTonnen = nutzlastTonnen;
	}
	
	@Override
	public void print() {
		System.out.printf("Der LKW der Marke %s kann %.2f Tonnen befördern und faehrt mit einer Geschwindigkeit von %d km/h.%n", this.marke, this.nutzlastTonnen, this.geschwindigkeit);
	}
	@Override
	public String fahrzeugTyp() {
		return "LKW";
	}
}
