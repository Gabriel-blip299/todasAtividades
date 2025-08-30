public class Atividade02_ManipulacaoVariavel {
    public static void main(String[] args) {
        //nome e idade
        String nome = "Laura";
        int idade = 19;

        // estimativa do salário e etc
        double salarioBruto = 2000;
        double salarioLiquido = salarioBruto - 1300;
        int trabalhou = 5;
        double salarioFinal = salarioBruto * trabalhou;

        // estimativa da media de compras e etc
        int produtos = 5;
        double valorCompras = 1000;
        double mediaProduto = valorCompras / produtos;

        //nome e seu salário
        String nomeSalario = "Seu nome : " + nome + " / Seu salário : " + salarioLiquido;

        System.out.println(nome);
        System.out.println(idade);
        System.out.println("salário bruto : " + salarioBruto);
        System.out.println("trabalhou : " + trabalhou + " anos");
        System.out.println("produtos : " + produtos);
        System.out.println("Cada compra custa : " + valorCompras);
        System.out.println(salarioFinal);
        System.out.println(salarioLiquido);
        System.out.println("média compras : " + mediaProduto);
        System.out.println(nomeSalario);
    }
}
