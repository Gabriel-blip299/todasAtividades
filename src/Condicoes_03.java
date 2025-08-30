import java.util.Scanner;

public class Condicoes_03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua média: ");
        int media = scanner.nextInt();

        if (media >= 8) {
            System.out.println("Aprovado");
        } else if (media >= 5 && media < 7 ) {
            System.out.println("Recuperação");
        } else if (media < 5) {
            System.out.println("Reprovado");
        }
        scanner.close();
    }
}
