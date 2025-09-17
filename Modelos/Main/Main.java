package Modelos.Main;

import Modelos.*;
import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // ===================== CRIAÇÃO DE LOJA E RELATÓRIO ===================== //
        Loja loja = new Loja();
        Relatorio relatorio = new Relatorio();

        // ===================== CRIAÇÃO DE JOGOS ===================== //
        Jogo jogo1 = new Jogo("1", "The Witcher 3", 99.90, "RPG", LocalDate.of(2015, 5, 19), "CD Projekt", "18+");
        Jogo jogo2 = new Jogo("2", "Dark Souls 3", 89.90, "RPG", LocalDate.of(2016, 4, 12), "FromSoftware", "16+");
        Jogo jogo3 = new Jogo("3", "CS:GO", 0.00, "FPS", LocalDate.of(2012, 8, 21), "Valve", "14+");
        Jogo jogo4 = new Jogo("4", "Elden Ring", 249.90, "RPG", LocalDate.of(2022, 2, 25), "FromSoftware", "16+");
        Jogo jogo5 = new Jogo("5", "Hades", 59.90, "Ação", LocalDate.of(2020, 9, 17), "Supergiant Games", "14+");

        loja.cadastrarJogo(jogo1);
        loja.cadastrarJogo(jogo2);
        loja.cadastrarJogo(jogo3);
        loja.cadastrarJogo(jogo4);
        loja.cadastrarJogo(jogo5);

        // ===================== CRIAÇÃO DE USUÁRIOS ===================== //
        Usuario u1 = new Usuario("U1", "Gabriel", "gabriel@email.com", "123");
        Usuario u2 = new Usuario("U2", "Maria", "maria@email.com", "123");

        // ===================== SALDO ===================== //
        u1.adicionarSaldo(300.0);
        u2.adicionarSaldo(150.0);

        // ===================== COMPRAS ===================== //
        u1.comprarJogo(jogo1); // Witcher 3
        u1.comprarJogo(jogo2); // Dark Souls
        u1.comprarJogo(jogo3); // CS:GO (free)

        u2.comprarJogo(jogo5); // Hades

        // ===================== PRESENTE ===================== //
        u1.comprarPresente(jogo4, u2); // Gabriel presenteia Maria com Elden Ring

        // ===================== WISHLIST ===================== //
        u1.adicionarWishlist(jogo5);
        u1.listarWishlist();

        // ===================== PERFIL ===================== //
        u1.exibirPerfil();
        u2.exibirPerfil();

        // ===================== FILTRO POR GÊNERO ===================== //
        u1.filtrarBibliotecaPorGenero("RPG");

        // ===================== AVALIAÇÕES ===================== //
        jogo1.avaliar(5, "Jogo incrível!");
        jogo2.avaliar(4, "Muito bom, mas difícil.");
        jogo1.listarReviews();

        // ===================== CONQUISTAS ===================== //
        jogo1.adicionarConquista("Matou o primeiro monstro!");
        jogo2.adicionarConquista("Derrotou o primeiro boss!");

        // ===================== DLC ===================== //
        Jogo dlc1 = new Jogo("6", "Blood and Wine", 49.90, "RPG", LocalDate.of(2016, 5, 31), "CD Projekt", "18+");
        jogo1.adicionarDLC(dlc1);
        jogo1.listarDLCs();

        // ===================== PROMOÇÕES ===================== //
        Promocao promoRPG = new Promocao("Promoção RPG", 20, LocalDate.now().minusDays(1), LocalDate.now().plusDays(5), Arrays.asList("RPG"));
        loja.adicionarPromocao(promoRPG);
        loja.listarJogos();

        // ===================== RELATÓRIOS ===================== //
        relatorio.registrarVenda(new Venda(u1, jogo1, LocalDate.now()));
        relatorio.registrarVenda(new Venda(u1, jogo2, LocalDate.now()));
        relatorio.registrarVenda(new Venda(u2, jogo5, LocalDate.now()));
        relatorio.registrarVenda(new Venda(u2, jogo4, LocalDate.now()));

        relatorio.vendasPorPeriodo(LocalDate.now().minusDays(2), LocalDate.now());
        relatorio.topJogosMaisVendidos(3);
        relatorio.relatorioPorGenero();
        relatorio.rankingUsuariosMaisGastaram();

        // ===================== SUGESTÕES ===================== //
        u1.sugestoesPersonalizadas(jogo1);
        System.out.println("\nSugestões na loja:");
        for (Jogo j : loja.sugerirJogos(jogo2)) {
            System.out.println("- " + j.getNome());
        }

        // ===================== JOGAR ===================== //
        u1.getBiblioteca().jogarJogoBiblioteca("The Witcher 3");
        u2.getBiblioteca().jogarJogoBiblioteca("Elden Ring");
    }
}
