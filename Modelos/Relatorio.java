package Modelos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Relatorio {
    private List<Venda> vendas;

    public Relatorio(){
        this.vendas = new ArrayList<>();
    }

    public void registrarVenda(Venda venda){
        vendas.add(venda);
    }

    // ================= RELATÓRIOS ================= //
    public void vendasPorPeriodo(LocalDate inicio, LocalDate fim){
        System.out.println("\n📊 Vendas de " + inicio + " até " + fim + ":");
        for(Venda v: vendas){
            if (!v.getData().isBefore(inicio) && !v.getData().isAfter(fim)) {
                System.out.println("- " + v.getJogo().getNome() + " | Comprador: " + v.getComprador().getNome() + " | Data: " + v.getData());
            }
        }
    }





    public void topJogosMaisVendidos(int top){
        Map<Jogo, Long> contagem = vendas.stream().collect(Collectors.groupingBy(Venda::getJogo, Collectors.counting()));

        System.out.println("\n🏆 Top " + top + " jogos mais vendidos:");
        contagem.entrySet().stream().sorted(Map.Entry.<Jogo, Long>comparingByValue().reversed()).limit(top).forEach(e -> System.out.println("- " + e.getKey().getNome() + " | Vendas: " + e.getValue()));
    }

    public void relatorioPorGenero(){
        Map<String, Long> generos=vendas.stream().collect(Collectors.groupingBy(v -> v.getJogo().getGenero(),Collectors.counting()));

        System.out.println("\n🎮 Vendas por gênero:");
        generos.forEach((genero, qtd) -> System.out.println("- " + genero + ": " + qtd + " vendas"));
    }

    public void rankingUsuariosMaisGastaram(){
        Map<Usuario, Double> gastos = new HashMap<>();

        for(Venda v : vendas){
            gastos.put(v.getComprador(), gastos.getOrDefault(v.getComprador(), 0.0) + v.getJogo().getPreco());
        }

        System.out.println("\n💰 Ranking de usuários que mais gastaram:");
        gastos.entrySet().stream().sorted(Map.Entry.<Usuario, Double>comparingByValue().reversed()).forEach(e -> System.out.println("- " + e.getKey().getNome() + " | R$" + e.getValue()));
    }
}
