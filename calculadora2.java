import java.util.Scanner;

public class calculadora2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro numero:");
        float a = scanner.nextInt();

        System.out.println("Digite o segundo numero:");
        float b = scanner.nextFloat();

        System.out.println("Escolha a operacao:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtracao");
        System.out.println("3 - Multiplicacao");
        System.out.println("4 - Divisao");

        String opcao = scanner.next();

        if (opcao.equals ("1")) {
            System.out.println("Resultado: " + (a + b));
        }

        if (opcao.equals ("2")) {
            System.out.println("Resultado: " + (a - b));
        }

        if (opcao.equals ("3")) {
            System.out.println("Resultado: " + (a * b));
        }

        if (opcao.equals ("4")) {
            System.out.println("Resultado: " + (a / b));
        }

        scanner.close();
    }
}