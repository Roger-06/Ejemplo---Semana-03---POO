import java.util.Scanner;

public class Triangulo {
    private double base;
    private double altura;
    
    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    
    public double calcularArea() {
        return (base * altura) / 2.0;
    }
    
    public String toString() {
        return "Base: " + base + ", Altura: " + altura + ", Area: " + calcularArea();
    }
}

class PruebaTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Base del triangulo: ");
        double base = scanner.nextDouble();
        System.out.print("Altura del triangulo: ");
        double altura = scanner.nextDouble();
        
        Triangulo triangulo = new Triangulo(base, altura);
        System.out.println(triangulo);
        
        scanner.close();
    }
}