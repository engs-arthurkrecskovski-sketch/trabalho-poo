package atv1;
public class MainInstrumento {
    public static void main(String[] args) {
        Instrumento v = new Violao();
        Instrumento b = new Bateria();

        v.tocar();
        b.tocar();
    }
}