import java.util.HashMap;
import java.util.Map;

public class Servidor {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   ⚙️ BACKEND GANGERS ONLINE (JAVA)      ");
        System.out.println("=========================================\n");

        // 1. Criando o Stock Base da Loja
        Map<Integer, Jogo> mapaDeJogos = new HashMap<>();
        mapaDeJogos.put(1, new Jogo(1, "Pokémon Red (Sony/Nintendo)", 49.99, 5));
        mapaDeJogos.put(2, new Jogo(2, "Zelda: Ocarina of Time", 59.99, 3));
        mapaDeJogos.put(3, new Jogo(3, "Celeste (Indie)", 19.99, 50));

        System.out.println("[STOCK] " + mapaDeJogos.size() + " títulos carregados com sucesso.");

        // 2. Criando um Cliente de Teste (Simulando uma conta no sistema)
        Cliente clienteTeste = new Cliente("ana@gangers.com", "gengar123");
        System.out.println("[USER] Conta criada para: " + clienteTeste.getEmail());

        // 3. Simulando um Login com Senha Correta
        String tentativaSenha = "gengar123";
        System.out.println("\n[LOGIN] A tentar entrar com o email: " + clienteTeste.getEmail());
        
        if (clienteTeste.verificarSenha(tentativaSenha)) {
            System.out.println("🔓 Login efetuado com sucesso! Bem-vinda à Gangers.");
            
            // 4. Simulando colocar um jogo no carrinho
            System.out.println("\n[COMPRA] A adicionar 'Pokémon Red' ao carrinho...");
            Jogo jogoEscolhido = mapaDeJogos.get(1); // Vai buscar o Pokémon
            
            clienteTeste.adicionarAoCarrinho(jogoEscolhido);
            
            // 5. Mostrando o resultado final
            System.out.println("\n--- Resumo do Carrinho ---");
            System.out.println("Item: " + clienteTeste.getCarrinho().get(0).getNome());
            System.out.println("Preço: " + clienteTeste.getCarrinho().get(0).getPreco() + "€");
            System.out.println("Stock atualizado do Pokémon na loja: " + jogoEscolhido.getStock() + " unidades.");
        } else {
            System.out.println("❌ Erro: Senha incorreta!");
        }
        
        System.out.println("\n=========================================");
    }
}