public class Quadrado {
    private double lado;

    public void setLado(double lado) {
        if (lado < 0) throw new RuntimeException("Lado inválido!");
        this.lado = lado;
    }

    public double area() {
        return lado * lado;
    }
}

public class TesteQuadrado {
    public static void main(String[] args) {
        Quadrado q = new Quadrado();
        q.setLado(1.5);
        System.out.println("Área do quadrado: " + q.area());
    }
}
