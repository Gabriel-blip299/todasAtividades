import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Condicoes_01 {
    public static void main(String[] args) {

        // verificação de idade
        int idade = 23;

        if (idade < 18) {
            System.out.println("Menor de idade");
        } else {
            System.out.println("Maior de idade");
        }

        // Classificação de nota
        int  nota = 6;

        if (nota >= 9) {
            System.out.println("Excelente");
        }else if (nota >= 7) {
            System.out.println("Bom");
        }else if (nota >= 5) {
            System.out.println("Satisfatório");
        } else if (nota < 5) {
            System.out.println("Insatisfatório");
        }

        // par ou ímpar
        int numeroInteiro = 24;
        if (numeroInteiro % 2 == 0) {
            System.out.println("È par");
        } else {
            System.out.println("È impar");
        }

        // verificação de login

        Scanner ler = new Scanner(System.in);
        String nome = "Gabriel";
        String senha = "12345";

        System.out.print("Digite um nome de usuário: ");
        String nome2 = ler.nextLine();

        System.out.print("Digite a senha de usuário: ");
        String senha2 = ler.nextLine();

        if(nome.equals(nome2) && senha.equals(senha2)) {
            System.out.println("Acesso permitido");
        }else{
            System.out.println("Acesso negado");
        }

        ler.close();

    }
}
