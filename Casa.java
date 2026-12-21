public class Casa extends Imovel {
    private static final double TAXA_LIMPEZA = 80;

    public Casa() {
        super();
    }

    public Casa(String titulo, double diaria, Anfitriao anfitriao) {
        super(titulo, diaria, anfitriao);
    }

    // Polimorfismo: a casa soma taxa de limpeza
    @Override
    public double calcularTotal(int noites) {
        return super.calcularTotal(noites) + TAXA_LIMPEZA;
    }

    @Override
    public String getTipo() {
        return "Casa";
    }
}
