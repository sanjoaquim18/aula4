package exercicios;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);
        Produto p = new Produto();
        Pagamento pg = new Pagamento();

        System.out.println("Código do produto cadastrado: ");
        p.setCodigo (sc.nextInt());
        System.out.println("Nome do produto cadastrado: ");
        p.setNome (sc.nextLine());
        System.out.println("Qual o peso/tamanho do produto cadastrado: ");
        p.setTamanhoPeso (sc.nextDouble());
        System.out.println("Qual a cor do produto cadastrado: ");
        p.setCor (sc.nextLine());
        System.out.println("Qual o valor do produto cadastrado: ");
        p.setValor (sc.nextDouble());
        System.out.println("Qual a quantidade em estoque do produto: ");
        p.setQuantidadeEstoque(sc.nextInt());

        System.out.println("Qual a forma de pagamento?(P,E,D, C: ");
        pg.setFormaPagamento(sc2.nextLine());




    }
}