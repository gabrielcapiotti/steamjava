package Modelos;

import java.time.LocalDate;

public class Venda {
    private Usuario comprador;
    private Jogo jogo;
    private LocalDate data;

    public Venda(Usuario comprador, Jogo jogo, LocalDate data){
        this.comprador = comprador;
        this.jogo = jogo;
        this.data = data;
    }

    public Usuario getComprador(){return comprador;}
    public Jogo getJogo(){return jogo;}
    public LocalDate getData(){return data;}
    
}
