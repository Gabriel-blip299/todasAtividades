public class Atividade03_ManipulacaoVariavel {
    public static void main(String[] args) {

        // informações principais
        String mouse = "Mouse Razer";
        double preco = 150;
        int produtosComprados = 10;
        double taxaImposto = (100 * 0.27);
        double lucro = (100 * 1.12);

        //preço total doque foi comprado
        double precoTotal = preco * produtosComprados;

        // preço total com valor dos impostos
        double precoTotalImpostos = precoTotal + (10 * taxaImposto);

        // lucro total bruto
        double lucroMouse = precoTotalImpostos + (10 * lucro);

        System.out.println("Item: " + mouse);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade de produtos comprados: " + produtosComprados);
        System.out.println("Taxa: " + taxaImposto);
        System.out.println("lucro: " + lucro);
        System.out.println("preço total: " + precoTotal);
        System.out.println("Preço com taxa: " + precoTotalImpostos);
        System.out.println("lucro bruto: " + lucroMouse);
    }
}
