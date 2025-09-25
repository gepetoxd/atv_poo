import java.util.Scanner;

public class Circunferencia {
    private double raio;

    public void setRaio(double raio) {
        if (raio < 0) throw new RuntimeException("Raio inválido!");
        this.raio = raio;
    }

    public double area() {
        return Math.PI * raio * raio;
    }
}

public class TesteCircunferencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Circunferencia c = new Circunferencia();

        System.out.print("Digite o raio: ");
        double r = sc.nextDouble();

        c.setRaio(r);
        System.out.println("Área da circunferência: " + c.area());
    }
}
