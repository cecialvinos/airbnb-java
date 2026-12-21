public class Apartamento extends Imovel {
    public Apartamento() {
        super();
    }

    public Apartamento(String titulo, double diaria, Anfitriao anfitriao) {
        super(titulo, diaria, anfitriao);
    }

    @Override
    public String getTipo() {
        return "Apartamento";
    }
}
