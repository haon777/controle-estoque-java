public class Produto {
    private String nome;
    private int quantidade;
    private double preco;

    public Produto(String nome, int quantidade, double preco) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    // Método para dar entrada no estoque
    public void adicionarEstoque(int qtd) {
        this.quantidade += qtd;
    }

    // Método para vender (dar saída)
    public void vender(int qtd) {
        if (qtd <= this.quantidade) {
            this.quantidade -= qtd;
            System.out.println(">>> Venda realizada!");
        } else {
            System.out.println(">>> Erro: Estoque insuficiente!");
        }
    }

    // Alerta de estoque baixo
    public boolean alertaEstoque() {
        return this.quantidade < 5;
    }

    // Getters
    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }
    public double getPreco() { return preco; }
}