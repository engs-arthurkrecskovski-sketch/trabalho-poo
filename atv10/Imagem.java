package atv10;
public class Imagem extends Arquivo {
    public Imagem(String nome) { this.nome = nome; }
    @Override
    public void abrir() { System.out.println("Mostrando foto: " + nome); }
}