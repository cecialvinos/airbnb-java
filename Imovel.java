public abstract class Imovel {
    // Encapsulamento: atributos privados, acesso por métodos
    private String titulo;
    private double diaria;
    private boolean disponivel;
    private Anfitriao anfitriao;

    public Imovel() {
        this.disponivel = true;
    }

    public Imovel(String titulo, double diaria, Anfitriao anfitriao) {
        setTitulo(titulo);
        setDiaria(diaria);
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

    public void setTitulo(String titulo) {
        if (!titulo.isEmpty()) {
            this.titulo = titulo;
        }
    }

    // Validação: a diária precisa ser maior que zero
    public void setDiaria(double diaria) {
        if (diaria > 0) {
            this.diaria = diaria;
        }
    }

    public void setAnfitriao(Anfitriao anfitriao) {
        this.anfitriao = anfitriao;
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
