package atv6;
public class Documentario extends Conteudo {
    public Documentario(String titulo) { this.titulo = titulo; }
    @Override
    public double getPreco() { return 5.0; }
}