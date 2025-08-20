public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente();

        // Preenchendo os atributos
        g.setNome("Carlos Silva");
        g.setSalario(5000.00);
        g.setSetor("Recursos Humanos");

        System.out.println("Nome: " + g.getNome());
        System.out.println("Salário: " + g.getSalario());
        System.out.println("Setor: " + g.getSetor());
    }
}