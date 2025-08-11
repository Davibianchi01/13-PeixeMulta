import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o peso dos peixes em quilos: ");
        double peso = en.nextDouble();

        double excesso = 0;
        double multa = 0;

        if (peso > 50) {
            excesso = peso - 50;
            multa = excesso * 4.0;
        }
        System.out.println("Excesso: " + excesso + " kg");
        System.out.println("Multa: R$ " + multa);
    }
}
