package atv7;
public class Economica extends Passagem {
    public Economica(double preco) { this.precoBase = preco; }
    @Override
    public double calcularPrecoFinal() { return precoBase * 1.10; }
}