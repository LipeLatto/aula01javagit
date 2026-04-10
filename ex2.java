import java.util.Scanner;
import java.util.Arrays;

public class ex2 {
    public static void main(String[] args) {

        String[] nome = {"João", "Maria", "Pedro", "Ana", "Lucas"};

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome: ");
        String nome1 = sc.nextLine();

        System.out.println("O nome digitado está no array? " + Arrays.asList(nome).contains(nome1));

        sc.close();
    }
}