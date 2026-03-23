import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitorText = new Scanner(System.in);
        Scanner leitorNum = new Scanner(System.in);
        ArrayList<Produto> estoque = new ArrayList<>();
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n--- SISTEMA DE ESTOQUE ---");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Venda (Dar Saida)");
            System.out.println("3 - Relatorio de Estoque");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = leitorNum.nextInt();

            if (opcao == 1) {
                System.out.print("Nome do Produto: ");
                String nome = leitorText.nextLine();
                System.out.print("Qtd Inicial: ");
                int qtd = leitorNum.nextInt();
                System.out.print("Preco: ");
                double preco = leitorNum.nextDouble();
                estoque.add(new Produto(nome, qtd, preco));

            } else if (opcao == 2) {
                for (int i = 0; i < estoque.size(); i++) {
                    System.out.println(i + " - " + estoque.get(i).getNome() + " (Disponivel: " + estoque.get(i).getQuantidade() + ")");
                }
                System.out.print("ID do produto: ");
                int id = leitorNum.nextInt();
                System.out.print("Qtd para vender: ");
                int qtdVenda = leitorNum.nextInt();
                estoque.get(id).vender(qtdVenda);

            } else if (opcao == 3) {
                System.out.println("\n--- RELATORIO GERAL ---");
                for (Produto p : estoque) {
                    String status = p.alertaEstoque() ? "[ATENCAO: ESTOQUE BAIXO]" : "[OK]";
                    System.out.printf("Produto: %s | Qtd: %d | Preco: R$%.2f | %s\n", 
                        p.getNome(), p.getQuantidade(), p.getPreco(), status);
                }
            }
        }
    }
}