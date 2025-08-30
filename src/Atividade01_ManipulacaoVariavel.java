public class Atividade01_ManipulacaoVariavel {
    public static void main(String[] args) {

        int idade = 18;
        int idadeDois = 18;
        int idadeFinal = idade + idadeDois;

        double altura = 1.70;
        double alturaMultiplicada = altura * 2;

        String ola = "olá";
        String nome = ola + " Cleiton";
        boolean estudante = false;

        System.out.println("idade: " + idade);
        System.out.println("altura: " + altura);
        System.out.println("É estudante?" + estudante);
        System.out.println("Soma das idades: " + idadeFinal);
        System.out.println("Altura dobrada: " + alturaMultiplicada);
        System.out.println(nome);
    }
}
