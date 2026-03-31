package atv3;
public class MainCalculadora {
    public static void main(String[] args) {
        Operacao op1 = new Soma();
        Operacao op2 = new Exponenciacao();

        System.out.println("Soma: " + op1.executar(10, 5));
        System.out.println("Potência: " + op2.executar(2, 3));
    }
}