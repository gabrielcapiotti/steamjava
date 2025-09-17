package Modelos;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private List<Jogo>jogos;

    public Carrinho(){
        this.jogos=new ArrayList<>();
    }

    public void adicionarJogo(Jogo jogo){
        jogos.add(jogo);
        System.out.println("Jogo '" + jogo.getNome() + "' adicionado ao carrinho.");
    }

    public void removerJogo(Jogo jogo){
        if (jogos.remove(jogo)) {
            System.out.println("Jogo '" + jogo.getNome() + "' removido do carrinho.");
        } else {
            System.out.println("Esse jogo não está no carrinho.");
        }
    }

    public void listarJogos(){
        System.out.println("\nJogos no carrinho:");
        if (jogos.isEmpty()) {
            System.out.println("O carrinho está vazio.");
            return;
        }
        for(Jogo j : jogos){
            System.out.println("- " + j.getNome() + " | R$ " + j.getPreco());
        }
        System.out.println("Total: R$ " + calcularTotal());
    }

    public void finalizarCompra(Biblioteca biblioteca){
        if (jogos.isEmpty()) {
            System.out.println("Carrinho vazio. Adicione jogos antes de finalizar a compra.");
            return;
        }
        for(Jogo j : jogos){
            biblioteca.adicionarJogo(j);
        }
        System.out.println("Compra finalizada! Os jogos foram adicionados à sua biblioteca.");
        jogos.clear();
    }

    public List<Jogo> getJogos(){
        return jogos;
    }

    private double calcularTotal() {
        double total = 0.0;
        for (Jogo jogo : jogos) {
            total += jogo.getPreco();
        }
        return total;
    }
}
