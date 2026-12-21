import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Airbnb airbnb = new Airbnb();

        // Dados de exemplo
        Anfitriao ana = new Anfitriao("Ana");
        airbnb.cadastrarImovel(new Casa("Casa na praia", 250, ana));
        airbnb.cadastrarImovel(new Apartamento("Apê no centro", 120, ana));

        System.out.print("Seu primeiro nome: ");
        Hospede hospede = new Hospede(scanner.next());

        int opcao;
        do {
            System.out.println("\n1-Listar imóveis  2-Reservar  3-Minhas reservas  4-Cancelar  0-Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();

            if (opcao == 1) {
                airbnb.listarImoveis();
            } else if (opcao == 2) {
                airbnb.listarImoveis();
                System.out.print("Número do imóvel: ");
                int numero = scanner.nextInt();
                System.out.print("Quantas noites: ");
                int noites = scanner.nextInt();
                airbnb.reservar(hospede, numero, noites);
            } else if (opcao == 3) {
                airbnb.listarReservas();
            } else if (opcao == 4) {
                airbnb.listarReservas();
                System.out.print("Número da reserva: ");
                airbnb.cancelarReserva(scanner.nextInt());
            }
        } while (opcao != 0);

        scanner.close();
    }
}
