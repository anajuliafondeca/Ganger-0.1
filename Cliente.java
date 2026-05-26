import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String email;
    private String senha;
    private List<Jogo> carrinho;

    public Cliente(String email, String senha) {
        this.email = email;
        this.senha = senha;
        this.carrinho = new ArrayList<>();
    }

    public String getEmail() { return email; }
    
    // Verifica se a senha inserida no login está correta
    public boolean verificarSenha(String senhaDigitada) {
        return this.senha.equals(senhaDigitada);
    }

    public List<Jogo> getCarrinho() { return carrinho; }

    public void adicionarAoCarrinho(Jogo jogo) {
        if (jogo.getStock() > 0) {
            carrinho.add(jogo);
            jogo.retirarDoStock(); // Atualiza o stock automaticamente!
        }
    }
}