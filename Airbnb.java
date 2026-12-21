import java.util.ArrayList;

// Guarda os imóveis e as reservas
public class Airbnb {
    private ArrayList<Imovel> imoveis = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();

    public void cadastrarImovel(Imovel imovel) {
        imoveis.add(imovel);
    }

    public void listarImoveis() {
        for (int i = 0; i < imoveis.size(); i++) {
            Imovel imovel = imoveis.get(i);
            String status = imovel.isDisponivel() ? "disponível" : "reservado";
            System.out.println((i + 1) + ". " + imovel.getTipo() + ": " + imovel.getTitulo()
                    + " | R$ " + imovel.getDiaria() + " por noite"
                    + " | anfitrião: " + imovel.getAnfitriao().getNome()
                    + " | " + status);
        }
    }

    public void reservar(Hospede hospede, int numero, int noites) {
        Imovel imovel = imoveis.get(numero - 1);

        if (!imovel.isDisponivel()) {
            System.out.println("Imóvel já reservado.");
            return;
        }

        imovel.setDisponivel(false);
        Reserva reserva = new Reserva(hospede, imovel, noites);
        reservas.add(reserva);
        System.out.println("Reserva feita: " + reserva.getResumo());
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("Nenhuma reserva.");
        }
        for (int i = 0; i < reservas.size(); i++) {
            System.out.println((i + 1) + ". " + reservas.get(i).getResumo());
        }
    }

    public void cancelarReserva(int numero) {
        Reserva reserva = reservas.remove(numero - 1);
        reserva.getImovel().setDisponivel(true);
        System.out.println("Reserva cancelada.");
    }
}
