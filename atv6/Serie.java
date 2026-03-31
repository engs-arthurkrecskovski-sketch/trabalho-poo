package atv6;
public class Serie extends Conteudo {
    private int qtdEpisodios;
    public Serie(String titulo, int qtdEpisodios) {
        this.titulo = titulo;
        this.qtdEpisodios = qtdEpisodios;
    }
    @Override
    public double getPreco() { return qtdEpisodios * 2.0; }
}