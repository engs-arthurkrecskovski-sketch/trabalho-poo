package atv7;
public class PrimeiraClasse extends Passagem {
    public PrimeiraClasse(double preco) { this.precoBase = preco; }
    @Override
    public double calcularPrecoFinal() { return precoBase * 2; }
}