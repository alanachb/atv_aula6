public class Main {
    public static void main(String[] args) {

        Retangulo r = new Retangulo();
        r.setCor("Azul");
        r.setPreenchida(true);
        r.setLargura(5.0);
        r.setAltura(3.0);

        System.out.println("Retângulo:");
        System.out.println("Cor: " + r.getCor());
        System.out.println("Preenchida: " + r.isPreenchida());
        System.out.println("Área: " + r.calcularArea());

        Circulo c = new Circulo();
        c.setCor("Vermelho");
        c.setPreenchida(false);
        c.setRaio(4.0);

        System.out.println("\nCírculo:");
        System.out.println("Cor: " + c.getCor());
        System.out.println("Preenchida: " + c.isPreenchida());
        System.out.println("Área: " + c.calcularArea());
    }
}