import java.util.Scanner;

public class Main {

    public static double media(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    public static String resultado(double media) {
        if (media >= 7) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }

    public static void mostrar(String nome, double media, String status) {
        System.out.println("Aluno: " + nome);
        System.out.println("Média: " + media);
        System.out.println("Status: " + status);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {

            System.out.print("Nome: ");
            String nome = scanner.next();

            System.out.print("Nota 1: ");
            double n1 = scanner.nextDouble();

            System.out.print("Nota 2: ");
            double n2 = scanner.nextDouble();

            System.out.print("Nota 3: ");
            double n3 = scanner.nextDouble();

            double m = media(n1, n2, n3);
            String status = resultado(m);

            mostrar(nome, m, status);
        }

        scanner.close();
    }
}