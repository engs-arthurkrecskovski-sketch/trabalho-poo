package atv8;
public class MainPagamento {
    public static void main(String[] args) {
        Loja minhaLoja = new Loja();
        MetodoPagamento cartao = new Credito();
        
        minhaLoja.finalizarCompra(cartao, 250.0);
    }
}