import java.util.Scanner;

public class Alunos {

    static double calcularMedia(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    static String verificarAprovacao(double media) {
        return media >= 7 ? "Aprovado" : "Reprovado";
    }

    static void exibirResultado(String nome, double media, String status) {
        System.out.println("Aluno: " + nome);
        System.out.printf("Média: %.2f%n", media);
        System.out.println("Status: " + status);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Nota 1: ");
            double n1 = scanner.nextDouble();
            System.out.print("Nota 2: ");
            double n2 = scanner.nextDouble();
            System.out.print("Nota 3: ");
            double n3 = scanner.nextDouble();
            scanner.nextLine(); // limpar buffer

            double media = calcularMedia(n1, n2, n3);
            String status = verificarAprovacao(media);
            exibirResultado(nome, media, status);
            System.out.println();
        }

        scanner.close();
    }
}