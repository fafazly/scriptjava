import java.util.Scanner;

public class Aula1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String resposta = "sim";

        while (resposta.equalsIgnoreCase("sim")) {
            System.out.println("digite a frase");
            String fraseCliente = scanner.nextLine();

            int pesoLogistica = calcularPeso(fraseCliente, new String[]{"loja", "buscar", "retirada", "endereço", "CEP"});
            int pesoFinanceiro = calcularPeso(fraseCliente, new String[]{"pagamento", "valor", "cobrado", "cartão"});
            int pesoProducao   = calcularPeso(fraseCliente, new String[]{"pedido", "calça", "produção", "tamanho"});

            if (pesoLogistica > (pesoFinanceiro + pesoProducao)) {
                System.out.println("Resposta: Nosso endereço é Rua X, nº Y...");
            } else if (pesoFinanceiro > pesoProducao) {
                System.out.println("Resposta: Verifiquei o pagamento, está aprovado.");
            } else {
                System.out.println("Resposta: Seu pedido está em produção.");
            }

            System.out.println("Deseja fazer outra pergunta? (sim/não)");
            resposta = scanner.nextLine();
        }

        System.out.println("Fim da conversa!");
        scanner.close();
    }

    // Função para contar quantas palavras-chave aparecem na frase
    public static int calcularPeso(String frase, String[] palavrasChave) {
        int peso = 0;
        frase = frase.toLowerCase();
        for (String palavra : palavrasChave) {
            if (frase.contains(palavra.toLowerCase())) {
                peso++;
            }
        }
        return peso;
    }
}