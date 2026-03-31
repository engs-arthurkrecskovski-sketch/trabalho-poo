package atv7;
public class MainPassagem {
    public static void main(String[] args) {
        Passagem p1 = new Economica(1000);
        Passagem p2 = new Executiva(1000);
        Passagem p3 = new PrimeiraClasse(1000);

        System.out.println("Económica: " + p1.calcularPrecoFinal());
        System.out.println("Executiva: " + p2.calcularPrecoFinal());
        System.out.println("1ª Classe: " + p3.calcularPrecoFinal());
    }
}