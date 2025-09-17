package Modelos;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Jogo> jogos;

    public Biblioteca(){
        this.jogos = new ArrayList<>();
    }
    // ================== Métodos ================== //
    public void adicionarJogo(Jogo jogo){
        if (!jogos.contains(jogo)) {
            jogos.add(jogo);
            System.out.println("✅ Jogo adicionado à biblioteca: " + jogo.getNome());
        } else {
            System.out.println("⚠️ O jogo " + jogo.getNome() + " já está na biblioteca!");
        }
    }

    public void listarJogos(){
        System.out.println("\n📚 Biblioteca do usuário:");
        if (jogos.isEmpty()) {
            System.out.println("Nenhum jogo na biblioteca ainda.");
        } else {
            for(Jogo j : jogos){
                System.out.println("- " + j);
            }
        }
    }

    public Jogo buscarJogoNome(String nome){
        for(Jogo j: jogos){
            if (j.getNome().equalsIgnoreCase(nome)) {
                return j;
            }
        }
        System.out.println("❌ Jogo não encontrado na biblioteca: " + nome);
        return null;
    }


    public void jogarJogoBiblioteca(String nome){
        Jogo jogo = buscarJogoNome(nome);
        if (jogo != null) {
            jogo.jogar(1.0); 
        }
    }

    public void removerJogoBiblioteca(String nome){
        Jogo jogo = buscarJogoNome(nome);
        if (jogo != null) {
            jogos.remove(jogo);
            System.out.println("🗑️ Jogo removido da biblioteca: " + nome);
        }
    }

    // ================== Getters ================== //
    public List<Jogo> getJogos(){
        return jogos;
    }

    public int getQuantidadeJogo() {
        return jogos.size();
    }
}
