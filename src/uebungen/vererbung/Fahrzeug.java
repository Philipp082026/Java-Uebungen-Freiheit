package uebungen.vererbung;

public class Fahrzeug {
	
	protected String marke;
	protected int geschwindigkeit;
	
	public Fahrzeug(String marke, int geschwindigkeit) {
		this.marke = marke;
		this.geschwindigkeit = geschwindigkeit;
	}
	
	public void beschleunigen(int delta) {
		this.geschwindigkeit = this.geschwindigkeit + delta;
	}
	public void print() {
		System.out.printf("Das Fahrzeug der Marke %s faehrt mit einer Geschwindigkeit von %d km/h.%n", this.marke, this.geschwindigkeit);
	}
	public String fahrzeugTyp() {
		return "Fahrzeug";
	}
}
