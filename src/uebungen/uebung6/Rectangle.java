package uebungen.uebung6;

public class Rectangle {
    
    private int a;
    private int b;
    
    public Rectangle() {
        this.a = 10;
        this.b = 20;
    }
    public Rectangle (int a, int b) {
        this.a = a;
        this.b = b;
    }
    // Objektmethoden
    public int area() {
        return this.a * this.b;
    }
    public int perimeter() { // Umfang
        return 2 * (this.a + this.b);
    }
    @Override
    public String toString() {
        return String.format("Rectangle : ( a=%d, b=%d, area=%d, perimeter=%d, diagonal=%.3f )", this.a, this.b, this.area(), this.perimeter(), this.diagonal());
    }
    public void print() {
        System.out.println(this.toString());
    }
    public boolean sidesAreEqual(Rectangle r) {
        return ((this.a == r.a && this.b == r.b) || (this.a == r.b && this.b == r.a));
    }
    public boolean areasAreEqual(Rectangle r) {
        return (this.area() == r.area());
    }
    public boolean perimeterAreEqual(Rectangle r) {
        return (this.perimeter() == r.perimeter());
    }
    public void printComparison(Rectangle r) {
        System.out.println("this      " + this.toString());
        System.out.println("the other " + r.toString());
        if (this.sidesAreEqual(r))
            System.out.println("sides are equal");
        else 
            System.out.println("sides are not equal");
        if (this.areasAreEqual(r))
            System.out.println("areas are equal");
        else 
            System.out.println("areas are not equal");
        if (this.perimeterAreEqual(r)) 
            System.out.println("perimeters are equal");
        else 
            System.out.println("perimeters are not equal");
        System.out.println();       
    }
    public double diagonal() {
        return Math.sqrt(this.a * this.a + this.b * this.b);
    }
}
