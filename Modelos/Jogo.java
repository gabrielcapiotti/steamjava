package Modelos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Jogo {
    private String id;
    private String nome;
    private double preco;
    private String genero;
    private LocalDate dataLancamento;
    private String desenvolvedor;
    private String classificacaoEtaria;
    
    private List<String> conquistas;
    private List<Integer> avaliacoes;
    private List<String> reviews;
    private double horasJogadas;
    private List<Jogo> dlcs;

    // ================== Construtor ================== //
    public Jogo(String id, String nome, double preco, String genero, LocalDate dataLancamento, String desenvolvedor, String classificacaoEtaria){
        this.id=id;
        this.nome=nome;
        this.preco=preco;
        this.genero=genero;
        this.dataLancamento = dataLancamento;
        this.desenvolvedor = desenvolvedor;
        this.classificacaoEtaria = classificacaoEtaria;

        this.conquistas = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
        this.reviews = new ArrayList<>();
        this.horasJogadas = 0.0;
        this.dlcs = new ArrayList<>();
    }
    // ================== Métodos ================== //
    public void jogar(double horas){
        if (horas <= 0) {
            System.out.println("❌ O tempo deve ser maior que 0.");
            return;
        }
        horasJogadas += horas;
        System.out.println("🎮 Jogando " + nome + " por " + horas + " horas. Total acumulado: " + horasJogadas + "h.");
    }

    public void adicionarConquista(String conquista){
        conquistas.add(conquista);
        System.out.println("🏆 Nova conquista desbloqueada em " + nome + ": " + conquista);
    }

    public void avaliar(int nota, String comentario){
        if (nota >= 1 && nota <= 5) {
            avaliacoes.add(nota);
            reviews.add(comentario);
            System.out.println("✅ Avaliação registrada para " + nome);
        } else {
            System.out.println("❌ Nota inválida! Digite entre 1 e 5.");
        }
    }

    public double getNotaMedia(){
        if (avaliacoes.isEmpty()) return 0;
        int soma = 0;
        for (int n : avaliacoes) soma += n;
        return (double) soma / avaliacoes.size();
    }

    public void listarReviews(){
        System.out.println("\n📝 Reviews de " + nome + ":");
        if (reviews.isEmpty()) {
            System.out.println("Nenhuma avaliação registrada.");
            return;
        }
        for (int i = 0; i < reviews.size(); i++){
            System.out.println("- Nota: " + avaliacoes.get(i) + " ⭐ | " + reviews.get(i));
        }
        System.out.println("⭐ Média: " + String.format("%.1f", getNotaMedia()) + " (" + avaliacoes.size() + " avaliações)");
    }

    // ================== DLCs ================== //
    public void adicionarDLC(Jogo dlc){
        dlcs.add(dlc);
        System.out.println("➕ DLC/Expansão '" + dlc.getNome() + "' adicionada ao jogo " + nome);
    }

    public void listarDLCs(){
        System.out.println("\n📦 DLCs/Expansões de " + nome + ":");
        if (dlcs.isEmpty()) {
            System.out.println("Nenhuma DLC adicionada.");
            return;
        }
        for(Jogo j : dlcs){
            System.out.println("- " + j.getNome() + " | R$" + j.getPreco());
        }
    }

    // ================== Getters ================== //
    public String getId(){return id;}
    public String getNome(){return nome;}
    public double getPreco(){return preco;}
    public String getGenero(){return genero;}
    public LocalDate getDataLancamento(){return dataLancamento;}
    public String getDesenvolvedor(){return desenvolvedor;}
    public String getClassificacaoEtaria(){return classificacaoEtaria;}
    public List<String> getConquistas(){return conquistas;}
    public double getHorasJogadas(){return horasJogadas;}
    public List<Jogo> getDlcs(){return dlcs;}

    @Override
    public String toString(){
        return "🎮 " + nome + " (" + genero + ") | R$" + preco + 
               " | Lançado em: " + dataLancamento +
               " | Desenvolvedor: " + desenvolvedor +
               " | Classificação: " + classificacaoEtaria +
               " | Nota Média: " + String.format("%.1f", getNotaMedia()) +
               " | Horas jogadas: " + horasJogadas + "h" +
               " | DLCs: " + dlcs.size();
    }

}
