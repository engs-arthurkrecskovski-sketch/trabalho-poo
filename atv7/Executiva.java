package atv7;
public class Executiva extends Passagem {
    public Executiva(double preco) { this.precoBase = preco; }
    @Override
    public double calcularPrecoFinal() { return precoBase * 1.50; }
}