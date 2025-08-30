import java.util.Scanner;

public class Condicoes_06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int num = scan.nextInt();

        if(num == 0){
            System.out.println("Seu numero é 0");
        }else if(num >= 1){
            System.out.println("Seu numero é positivo");
        }else {
            System.out.println("Seu numero é negativo");
        }
        scan.close();
    }
}
