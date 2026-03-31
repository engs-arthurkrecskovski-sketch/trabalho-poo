package atv10;
public class MainArquivos {
    public static void main(String[] args) {
        Pasta minhaPasta = new Pasta();
        minhaPasta.adicionar(new Imagem("ferias.jpg"));
        minhaPasta.adicionar(new Texto("notas.txt"));

        minhaPasta.abrirTodos();
    }
}