public abstract class Imovel {
    // Encapsulamento: atributos privados, acesso por métodos
    private String titulo;
    private double diaria;
    private boolean disponivel;
    private Anfitriao anfitriao;

    public Imovel(String titulo, double diaria, Anfitriao anfitriao) {
        this.titulo = titulo;
        this.diaria = diaria;
        this.anfitriao = anfitriao;
        this.disponivel = true;
    }

    // Cada tipo de imóvel pode mudar este cálculo
    public double calcularTotal(int noites) {
        return diaria * noites;
    }

    public abstract String getTipo();

    public String getTitulo() {
        return titulo;
    }

    public double getDiaria() {
        return diaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Anfitriao getAnfitriao() {
        return anfitriao;
    }
}
