public class Jogo {
    private int id;
    private String nome;
    private double preco;
    private int stock;

    // Construtor (serve para criar o jogo)
    public Jogo(int id, String nome, double preco, int stock) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.stock = stock;
    }

    // Métodos para o sistema ler e alterar os dados do jogo
    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getStock() { return stock; }

    public void retirarDoStock() {
        if (this.stock > 0) {
            this.stock--;
        }
    }
}