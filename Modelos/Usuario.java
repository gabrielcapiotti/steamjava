package Modelos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String id;
    private String nome;
    private String email;
    private String senha;
    private double saldo;
    private List<Usuario>amigos;
    private Biblioteca biblioteca;
    private List<Jogo> wishlist;
    private List<String> historicoTransacoes;
    private Relatorio relatorio; // Declare relatorio

    public Usuario(String id, String nome, String email, String senha){
        this.id=id;
        this.nome=nome;
        this.email=email;
        this.senha=senha;
        this.saldo=0.0;
        this.amigos = new ArrayList<>();
        this.biblioteca = new Biblioteca();
        this.historicoTransacoes = new ArrayList<>();
        this.relatorio = new Relatorio(); // Initialize relatorio
        this.historicoTransacoes = new ArrayList<>();
    }
    // ==================== SALDO E COMPRAS ==================== //
    public void adicionarSaldo(double valor){
        this.saldo += valor;
        historicoTransacoes.add("Adicionado R$" + valor + " ao saldo.");
    }

    public void comprarJogo(Jogo jogo){
        if (saldo >= jogo.getPreco()) {
            saldo -= jogo.getPreco();
            biblioteca.adicionarJogo(jogo);
            historicoTransacoes.add("Compra: " + jogo.getNome() + " - R$" + jogo.getPreco());

            relatorio.registrarVenda(new Venda(this, jogo, LocalDate.now()));
           
           
            System.out.println(nome + " comprou " + jogo.getNome());
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    public void comprarPresente(Jogo jogo, Usuario amigo){
        if (saldo >= jogo.getPreco()) {
            saldo -= jogo.getPreco();
            amigo.getBiblioteca().adicionarJogo(jogo);
            historicoTransacoes.add("Presenteado: " + amigo.getNome() + " com " + jogo.getNome());
            System.out.println(nome + " presenteou " + amigo.getNome() + " com o jogo " + jogo.getNome());
        } else {
            System.out.println("Saldo insuficiente para presentear!");
        }
    }

    // ==================== AMIGOS ==================== //
    public void adicionarAmigo(Usuario amigo){
        amigos.add(amigo);
        System.out.println(nome + " adicionou " + amigo.getNome() + " como amigo.");
    }

    // ==================== WISHLIST ==================== //
    public void adicionarWishlist(Jogo jogo){
        if (!wishlist.contains(jogo)) {
            wishlist.add(jogo);
            System.out.println(jogo.getNome()+"adicionado à wishlist de " + nome);
        } else {
            System.out.println("⚠ O jogo já está na wishlist.");
        }
    }

    public void removerWishlist(Jogo jogo){
        if (wishlist.remove(jogo)) {
            System.out.println(jogo.getNome()+" removido da wishlist.");
        } else {
            System.out.println("⚠ O jogo não está na wishlist.");
        }
    }

    public void listarWishlist(){
        System.out.println("\n📌 Wishlist de " + nome + ":");
        if (wishlist.isEmpty()) {
            System.out.println("Nenhum jogo na lista de desejos.");
        } else {
            for(Jogo j : wishlist){
                System.out.println("- " + j.getNome() + " | " + j.getGenero() + " | R$" + j.getPreco());
            }
        }
    }
    // ==================== PERFIL ==================== //

    public void filtrarBibliotecaPorGenero(String genero){
        System.out.println("\n🎮 Jogos de " + nome + " no gênero: " + genero);
        boolean encontrado = false;
        for(Jogo j : biblioteca.getJogos()){
            if (j.getGenero().equalsIgnoreCase(genero)) {
                System.out.println("- " + j.getNome());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nenhum jogo encontrado nesse gênero.");
        }
    }

    public void exibirPerfil(){
        System.out.println("\n=== Perfil de " + nome + " ===");
        System.out.println("📧 Email: " + email);
        System.out.println("💰 Saldo: R$" + saldo);
        System.out.println("🎮 Jogos na biblioteca: " + biblioteca.getQuantidadeJogo());
        System.out.println("📌 Jogos na wishlist: " + wishlist.size());
        System.out.println("👥 Amigos: " + amigos.size());
        System.out.println("\n📜 Histórico de transações:");
        if (historicoTransacoes.isEmpty()) {
            System.out.println(" - Nenhuma transação realizada.");
        } else {
            for(String transacao : historicoTransacoes){
                System.out.println(" - " + transacao);
        }
    }
}

    // ==================== BIBLIOTECA ==================== //
    public void verBiblioteca(){
        biblioteca.listarJogos();
    }

    public Biblioteca getBiblioteca(){
        return biblioteca;
    }

    // ==================== GETTERS ==================== //
    public String getId(){return id;}
    public String getNome(){return nome;}
    public double getSaldo(){return saldo;}
    public String getSenha(){return senha;}


    // ==================== SUGESTÕES ==================== //
    public void sugestoesPersonalizadas(Jogo jogo){
        System.out.println("\n✨ Quem comprou " + jogo.getNome() + " também comprou:");
        for(Jogo j : biblioteca.getJogos()){
            if (!j.equals(jogo) && j.getGenero().equalsIgnoreCase(jogo.getGenero())) {
                System.out.println("- " + j.getNome());
            }
        }
    }
}