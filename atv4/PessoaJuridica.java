package atv4;
public class PessoaJuridica extends Contribuinte {
    public PessoaJuridica(double renda) { this.rendaBruta = renda; }
    @Override
    public double calcularImposto() { return rendaBruta * 0.10; }
}