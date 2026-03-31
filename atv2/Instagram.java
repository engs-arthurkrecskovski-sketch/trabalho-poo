package atv2;
public class Instagram extends RedeSocial {
    public Instagram(String usuario) { this.usuario = usuario; }

    @Override
    public void postar(String mensagem) {
        System.out.println("Postou foto no feed: " + mensagem);
    }
}