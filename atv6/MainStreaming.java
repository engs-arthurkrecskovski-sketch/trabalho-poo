package atv6;
public class MainStreaming {
    public static void main(String[] args) {
        Conteudo f = new Filme("Matrix");
        Conteudo s = new Serie("The Office", 10);
        
        System.out.println(f.titulo + " Preço: R$ " + f.getPreco());
        System.out.println(s.titulo + " Preço: R$ " + s.getPreco());
    }
}