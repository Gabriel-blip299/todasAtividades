import java.util.Scanner;

public class Condicoes_07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite o valor da sua compra: ");
        double compra = scan.nextDouble();

        double percentual = 0;
        double desconto = 0;
        double valorFinal = 0;

        if ( compra > 500){
            desconto = 0.20 * compra;
            percentual = 20;
            valorFinal = compra - desconto;
        }else if (compra >= 200 && compra <= 500){
            desconto = 0.10 * compra;
            percentual = 10;
            valorFinal = compra - desconto;
        }else if (compra >= 100 && compra <= 199.99){
            desconto = 0.05 * compra;
            percentual = 5;
            valorFinal = compra - desconto;
        }else if (compra < 100){
            System.out.println("Sem desconto");
        }

        System.out.println("Valor da compra: " + compra);
        System.out.println("Percentual da compra: " + percentual);
        System.out.println("Desconto da compra: " + desconto);
        System.out.println("Valor final do desconto: " + valorFinal);
        scan.close();
        }
    }