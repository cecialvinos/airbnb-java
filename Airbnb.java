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

        if (noites < 1) {
            System.out.println("A reserva precisa de pelo menos 1 noite.");
            return;
        }

        imovel.setDisponivel(false);
        Reserva reserva = new Reserva(hospede, imovel, noites);
        reservas.add(reserva);
        System.out.println("Reserva feita: " + reserva.getResumo());
    }

    // Dono: só os imóveis dele
    public void listarImoveisDoAnfitriao(Anfitriao anfitriao) {
        for (Imovel imovel : imoveis) {
            if (imovel.getAnfitriao().getNome().equals(anfitriao.getNome())) {
                String status = imovel.isDisponivel() ? "disponível" : "reservado";
                System.out.println(imovel.getTipo() + ": " + imovel.getTitulo()
                        + " | R$ " + imovel.getDiaria() + " por noite | " + status);
            }
        }
    }

    // Dono: só as reservas feitas nos imóveis dele
    public void listarReservasDoAnfitriao(Anfitriao anfitriao) {
        for (Reserva reserva : reservas) {
            if (reserva.getImovel().getAnfitriao().getNome().equals(anfitriao.getNome())) {
                System.out.println(reserva.getResumo());
            }
        }
    }

    // Cliente: só as reservas dele
    public void listarReservasDoHospede(Hospede hospede) {
        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).getHospede().getNome().equals(hospede.getNome())) {
                System.out.println((i + 1) + ". " + reservas.get(i).getResumo());
            }
        }
    }

    public void cancelarReserva(Hospede hospede, int numero) {
        Reserva reserva = reservas.get(numero - 1);

        if (!reserva.getHospede().getNome().equals(hospede.getNome())) {
            System.out.println("Essa reserva não é sua.");
            return;
        }

        reservas.remove(reserva);
        reserva.getImovel().setDisponivel(true);
        System.out.println("Reserva cancelada.");
    }
}
