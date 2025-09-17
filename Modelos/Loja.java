package Modelos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Loja {
    private List<Jogo> jogos;
    private List<Promocao> promocoes;

    public Loja(){
        this.jogos = new ArrayList<>();
        this.promocoes = new ArrayList<>();
    }


    // ---------- Cadastro e gerenciamento ---------- //
    public void cadastrarJogo(Jogo jogo){
        jogos.add(jogo);
        System.out.println("Jogo '" + jogo.getNome() + "' cadastrado na loja!");
    }

    public boolean removerJogo(String nome){
        Jogo jogo = buscarJogo(nome);
        if (jogo != null) {
            jogos.remove(jogo);
            System.out.println("Jogo '" + nome + "' removido da loja.");
            return true;
        }
        return false;
    }

    public boolean temJogos(){
        return !jogos.isEmpty();
    }

    // ---------- Listagem ---------- //
    public void listarJogos(){
        System.out.println("\nJogos disponíveis na loja: ");
        if (jogos.isEmpty()) {
            System.out.println("Nenhum jogo disponível no momento.");
        }

        for(Jogo j : jogos){
            double precoFinal = getPrecoComPromocao(j);
            String infoPromocao = precoFinal < j.getPreco()?
            " (Promoção! De R$ " + j.getPreco() + " por R$ " + precoFinal + ")" : 
            " | R$ " + j.getPreco();

            System.out.println("- " + j.getNome() + " | Gênero: " + j.getGenero() + infoPromocao);
        }
    }

    // ---------- Busca e filtros ---------- //

    public Jogo buscarJogo(String nome){
        for(Jogo j : jogos){
            if (j.getNome().equalsIgnoreCase(nome)) {
                return j;                
            }
        }
        return null;
    }

    public List<Jogo>buscarPorGenero(String genero){
        List<Jogo> encontrados = new ArrayList<>();
        for(Jogo j : jogos){
            if (j.getGenero().equalsIgnoreCase(genero)) {
                encontrados.add(j);
            }
        }
        return encontrados;
    }

    public List<Jogo> buscarPorPreco(double minimo, double maximo){
        List<Jogo> encontrados = new ArrayList<>();
        for(Jogo j : jogos){
            double precoFinal = getPrecoComPromocao(j);
            if (precoFinal >= minimo && precoFinal <= maximo) {
                encontrados.add(j);
            }
        }
        return encontrados;
    }

    // ---------- Ordenação ---------- //
    public void OrdenarPorPreco(){
        Collections.sort(jogos, Comparator.comparingDouble(Jogo::getPreco));
    }

    public void ordenarPorNome(){
        Collections.sort(jogos, Comparator.comparing(Jogo::getNome));
    }

    // ---------- Promoções ---------- //

    public void adicionarPromocao(Promocao promocao){
        promocoes.add(promocao);
        System.out.println("Promoção '" + promocao.getNome() + "' adicionada!");
    }

    public double getPrecoComPromocao(Jogo jogo){
        double preco = jogo.getPreco();
        for(Promocao p : promocoes){
            if (p.estaAtiva() && p.aplicaAoGenero(jogo.getGenero())) {
                preco = p.aplicarDesconto(preco);
            }
        }
        return preco;
    }

    // ---------- Sugestões ----------
    public List<Jogo> sugerirJogos(Jogo base){
        List<Jogo> sugestoes = new ArrayList<>();
        for(Jogo j : jogos){
            if(!j.equals(base) && j.getGenero().equalsIgnoreCase(base.getGenero())){
                sugestoes.add(j);
            }
        }
        return sugestoes;
    }
}
