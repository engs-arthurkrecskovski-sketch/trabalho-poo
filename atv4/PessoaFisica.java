package atv4;
public class PessoaFisica extends Contribuinte {
    public PessoaFisica(double renda) { this.rendaBruta = renda; }
    @Override
    public double calcularImposto() { return rendaBruta * 0.15; }
}