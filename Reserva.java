public class Reserva {
    private Hospede hospede;
    private Imovel imovel;
    private int noites;

    public Reserva() {
    }

    public Reserva(Hospede hospede, Imovel imovel, int noites) {
        this.hospede = hospede;
        this.imovel = imovel;
        setNoites(noites);
    }

    public int getNoites() {
        return noites;
    }

    public void setNoites(int noites) {
        if (noites > 0) {
            this.noites = noites;
        }
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }

    public void setImovel(Imovel imovel) {
        this.imovel = imovel;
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
