import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Condicoes_05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite a temperatura: ");
        double temperatura = scan.nextDouble();


        if (temperatura > 30){
            System.out.println("Quente");
        } else if ( temperatura > 15 && temperatura < 30) {
            System.out.println("agraável");
        } else if (temperatura < 15) {
            System.out.println("frio");
        }
        scan.close();
    }
}