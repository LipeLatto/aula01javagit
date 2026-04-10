import java.util.Scanner;

public class ex1 {

    static void media(int x, int y, int z, int w, int v) {
        double media = (x + y + z + w + v) / 5.0;
        System.out.println("A média é: " + media);
    }

    static void mostrarNomes(String nome1, String nome2, String nome3, String nome4, String nome5) {
        System.out.println("Os alunos são: " + nome1 + ", " + nome2 + ", " + nome3 + ", " + nome4 + ", " + nome5);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nomes
        System.out.println("Digite o nome do aluno: ");
        String nome1 = scanner.nextLine();

        System.out.println("Digite o nome do aluno: ");
        String nome2 = scanner.nextLine();

        System.out.println("Digite o nome do aluno: ");
        String nome3 = scanner.nextLine();

        System.out.println("Digite o nome do aluno: ");
        String nome4 = scanner.nextLine();

        System.out.println("Digite o nome do aluno: ");
        String nome5 = scanner.nextLine();

        mostrarNomes(nome1, nome2, nome3, nome4, nome5);

        // notas
        System.out.println("Digite a primeira nota: ");
        int x = scanner.nextInt();

        System.out.println("Digite a segunda nota: ");
        int y = scanner.nextInt();

        System.out.println("Digite a terceira nota: ");
        int z = scanner.nextInt();

        System.out.println("Digite a quarta nota: ");
        int w = scanner.nextInt();

        System.out.println("Digite a quinta nota: ");
        int v = scanner.nextInt();

        media(x, y, z, w, v);
        System.out.println("Os alunos acima da media são: ");
            
            if (x > (x + y + z + w + v) / 5.0) {
                System.out.println(nome1);
            }
            if (y > (x + y + z + w + v) / 5.0) {
                System.out.println(nome2);
            }
            if (z > (x + y + z + w + v) / 5.0) {
                System.out.println(nome3);
            }
            if (w > (x + y + z + w + v) / 5.0) {
                System.out.println(nome4);
            }
            if (v > (x + y + z + w + v) / 5.0) {
                System.out.println(nome5);
            }
            System.out.println("A maior nota é:");
            int maior = x;
            if (y > maior) {
                maior = y;
            }
            if (z > maior) {
                maior = z;
            }
            if (w > maior) {
                maior = w;
            }
            if (v > maior) {
                maior = v;
            }
            System.out.println(maior);
            System.out.println("A menor nota é:");
            int menor = x;
            if (y < menor) {
                menor = y;
            }
            if (z < menor) {
                menor = z;
            }
            if (w < menor) {
                menor = w;
            }
            if (v < menor) {
                menor = v;
            }
            System.out.println(menor);

        scanner.close();
    }
}