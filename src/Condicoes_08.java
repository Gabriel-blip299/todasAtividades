import java.util.Scanner;

public class Condicoes_08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite o salário bruto: ");
                double salarioBruto = scan.nextDouble();

        System.out.println("Quantos anos trabalhou: ");
                int anosTrabalhou = scan.nextInt();

                double bonus = 0;
                double imposto = 0;

                if (anosTrabalhou > 10){
                        bonus = (0.10 * salarioBruto) / 100;
                }else if( anosTrabalhou > 5){
                    bonus = (0.05 * salarioBruto) / 100;
                }

                double salarioComBonus = salarioBruto + bonus;

                if (salarioBruto > 5000) {
                    imposto = 0.27 * salarioComBonus;
                } else if (salarioBruto >= 3000) {
                    imposto = 0.18 * salarioComBonus;
                } else {
                    imposto = 0.10 * salarioComBonus;
                }

                double salarioLiquido = salarioComBonus - imposto;

            System.out.println("Seu salário bruto é: " + salarioBruto);
            System.out.println("Seu bonus é: " + bonus);
            System.out.println("Seu imposto é: " + imposto);
            System.out.println("Seu salário liquido é: " + salarioLiquido);
            System.out.println(salarioComBonus);
            scan.close();
    }
}
