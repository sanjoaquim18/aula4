package Exercicio;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Produto p = new Produto();
        Pagamento pg = new Pagamento();

        // Cadastro do produto
        System.out.print("Código: ");
        p.setCodigo(sc.nextInt());
        sc.nextLine();

        System.out.print("Nome: ");
        p.setNome(sc.nextLine());

        System.out.print("Tamanho/Peso: ");
        p.setTamanho(sc.nextLine());

        System.out.print("Cor: ");
        p.setCor(sc.nextLine());

        System.out.print("Valor: ");
        p.setValor(sc.nextDouble());

        System.out.print("Estoque: ");
        p.setEstoque(sc.nextInt());

        // Venda
        System.out.print("\nQuantidade para venda: ");
        int qtd = sc.nextInt();

        double total = p.vender(qtd);

        if (total == -1) {
            System.out.println("Estoque insuficiente!");
            return;
        }

        // Pagamento
        System.out.println("\nForma de pagamento:");
        System.out.println("1 - Pix");
        System.out.println("2 - Espécie");
        System.out.println("3 - Transferência");
        System.out.println("4 - Débito");
        System.out.println("5 - Crédito");
        int opcao = sc.nextInt();

        if (opcao >= 1 && opcao <= 4) {

            double valorFinal = pg.pagarAVista(total);
            System.out.printf("Valor com desconto: R$ %.2f%n", valorFinal);

            if (opcao == 2) {
                System.out.print("Valor pago: ");
                double pago = sc.nextDouble();

                if (pago > valorFinal) {
                    System.out.printf("Troco: R$ %.2f%n", pg.calcularTroco(pago));
                } else if (pago < valorFinal) {
                    System.out.println("Valor insuficiente!");
                } else {
                    System.out.println("Pagamento exato!");
                }
            }

        } else if (opcao == 5) {

            double valorFinal = pg.pagarCredito(total);
            System.out.printf("3x de R$ %.2f%n", pg.calcularParcela());

        } else {
            System.out.println("Opção inválida!");
        }

        // Resumo
        System.out.println("\n--- RESUMO ---");
        System.out.println("Produto: " + p.getNome());
        System.out.println("Quantidade vendida: " + qtd);
        System.out.printf("Valor final: R$ %.2f%n", pg.getValorFinal());
        System.out.println("Estoque restante: " + p.getEstoque());

        sc.close();
    }
}