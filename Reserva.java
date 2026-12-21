public class Reserva {
    private Hospede hospede;
    private Imovel imovel;
    private int noites;

    public Reserva(Hospede hospede, Imovel imovel, int noites) {
        this.hospede = hospede;
        this.imovel = imovel;
        this.noites = noites;
    }

    public Hospede getHospede() {
        return hospede;
    }

    public Imovel getImovel() {
        return imovel;
    }

    public String getResumo() {
        return hospede.getNome() + " - " + imovel.getTitulo() + " - "
                + noites + " noite(s) - R$ " + imovel.calcularTotal(noites);
    }
}
