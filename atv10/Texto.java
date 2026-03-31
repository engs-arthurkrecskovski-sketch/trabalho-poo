package atv10;
public class Texto extends Arquivo {
    public Texto(String nome) { this.nome = nome; }
    @Override
    public void abrir() { System.out.println("Lendo texto: " + nome); }
}