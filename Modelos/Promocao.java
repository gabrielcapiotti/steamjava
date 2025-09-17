package Modelos;

import java.time.LocalDate;
import java.util.List;

public class Promocao {
    private String nome;
    private double percentualDesconto;
    private LocalDate inicio;
    private LocalDate fim;
    private List<String> generosAplicaveis;

    public Promocao(String nome, double percentualDesconto, LocalDate inicio, LocalDate fim, List<String> generosAplicaveis){
        this.nome = nome;
        this.percentualDesconto = percentualDesconto;
        this.inicio = inicio;
        this.fim = fim;
        this.generosAplicaveis = generosAplicaveis;
    }

    public boolean estaAtiva(){
        LocalDate hoje = LocalDate.now();
        return (hoje.isEqual(inicio) || hoje.isAfter(inicio)) &&  (hoje.isEqual(fim) || hoje.isBefore(fim));
    }

    public double aplicarDesconto(double precoOriginal){
        if (estaAtiva()) {
            return precoOriginal * (1 - percentualDesconto / 100);
        }
        return precoOriginal;
    }

    public boolean aplicaAoGenero(String genero){
        return generosAplicaveis == null || generosAplicaveis.isEmpty() || generosAplicaveis.contains(genero);
    }

    public String getNome(){
        return nome;
    }

    public double getPercentualDesconto(){
        return percentualDesconto;
    }

    public LocalDate getInicio(){
        return inicio;
    }

    public LocalDate getFim(){
        return fim;
    }

    public List<String> getGenerosAplicaveis(){
        return generosAplicaveis;
    }

    @Override
        public String toString() {
            return nome + " | " + percentualDesconto + "% de desconto | " + inicio + " até " + fim;
        }

}
