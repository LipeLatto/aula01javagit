import java.util.Scanner;

public class trabalhoavaliativo {

    static double saldo = 0;

    public static void verSaldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public static void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado. Novo saldo: R$ " + saldo);
        } else {
            System.out.println("Valor inválido ou saldo insuficiente.");
        }
    }

    public static void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado. Novo saldo: R$ " + saldo);
        } else {
            System.out.println("Valor inválido.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcao = 0;

        System.out.print("Digite o número da conta: ");
        int conta = sc.nextInt();

        do {
            System.out.println("\nMenu:");
            System.out.println("1 - Ver saldo");
            System.out.println("2 - Sacar");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    verSaldo();
                    break;

                case 2:
                    System.out.print("Valor para saque: ");
                    double saque = sc.nextDouble();
                    sacar(saque);
                    break;

                case 3:
                    System.out.print("Valor para depósito: ");
                    double deposito = sc.nextDouble();
                    depositar(deposito);
                    break;

                case 4:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 4);

        sc.close();
    }
}