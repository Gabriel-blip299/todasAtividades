import java.util.Scanner;

public class Condicoes_04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double num = scan.nextDouble();

        System.out.print("Digite outro numero: ");
        double num2 = scan.nextDouble();

        scan.nextLine();

        System.out.print("Digite uma operacao: ");
        String operacao = scan.nextLine();

        double resposta = 0;

        switch (operacao) {
            case "+":
                resposta = num + num2;
                break;
            case  "-":
                resposta = num - num2;
                break;
            case "*":
                resposta = num * num2;
                break;
            case "/":
                if (num != 0){
                    resposta = num / num2;
                }else {
                    System.out.println("Erro, divisão por 0: ");
                    return;
                }
                break;
            default:
                System.out.println("Operação invalida!");
                return;
        }
        System.out.println("Resposta: " + resposta);
    }
}
