import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Airbnb airbnb = new Airbnb();

    public static void main(String[] args) {
        // Dados de exemplo
        Anfitriao ana = new Anfitriao("Ana");
        airbnb.cadastrarImovel(new Casa("Casa na praia", 250, ana));
        airbnb.cadastrarImovel(new Apartamento("Apê no centro", 120, ana));

        int tipo;
        do {
            System.out.println("\nQuem está entrando?  1-Dono do imóvel  2-Cliente  3-Demonstração de POO  0-Encerrar");
            tipo = lerNumero("Opção: ");

            if (tipo == 1) {
                menuAnfitriao(new Anfitriao(lerTexto("Seu nome: ")));
            } else if (tipo == 2) {
                menuHospede(new Hospede(lerTexto("Seu nome: ")));
            } else if (tipo == 3) {
                demonstrar();
            }
        } while (tipo != 0);
    }

    // Mostra os conceitos pedidos na atividade
    private static void demonstrar() {
        // Objetos criados com os dois tipos de construtor
        Anfitriao dono = new Anfitriao("Carlos");
        Casa casa = new Casa();
        Apartamento apartamento = new Apartamento("Studio", 100, dono);

        // Alterando atributos com setters
        casa.setTitulo("Casa de campo");
        casa.setDiaria(200);
        casa.setAnfitriao(dono);

        // Consultando com getters (herdados de Imovel e Usuario)
        System.out.println(casa.getTitulo() + " - dono: " + casa.getAnfitriao().getNome());
        System.out.println("Diária: R$ " + casa.getDiaria());

        // Validação: valor negativo é ignorado
        casa.setDiaria(-50);
        System.out.println("Após tentar -50: R$ " + casa.getDiaria());

        // Mesmo método, resultados diferentes (polimorfismo)
        System.out.println("Casa, 2 noites: R$ " + casa.calcularTotal(2));
        System.out.println("Apartamento, 2 noites: R$ " + apartamento.calcularTotal(2));
    }

    private static void menuAnfitriao(Anfitriao anfitriao) {
        int opcao;
        do {
            System.out.println("\n[Dono] 1-Cadastrar imóvel  2-Meus imóveis  3-Reservas recebidas  0-Voltar");
            opcao = lerNumero("Opção: ");

            if (opcao == 1) {
                cadastrarImovel(anfitriao);
            } else if (opcao == 2) {
                airbnb.listarImoveisDoAnfitriao(anfitriao);
            } else if (opcao == 3) {
                airbnb.listarReservasDoAnfitriao(anfitriao);
            }
        } while (opcao != 0);
    }

    private static void menuHospede(Hospede hospede) {
        int opcao;
        do {
            System.out.println("\n[Cliente] 1-Listar imóveis  2-Reservar  3-Minhas reservas  4-Cancelar  0-Voltar");
            opcao = lerNumero("Opção: ");

            if (opcao == 1) {
                airbnb.listarImoveis();
            } else if (opcao == 2) {
                airbnb.listarImoveis();
                int numero = lerNumero("Número do imóvel: ");
                int noites = lerNumero("Quantas noites: ");
                airbnb.reservar(hospede, numero, noites);
            } else if (opcao == 3) {
                airbnb.listarReservasDoHospede(hospede);
            } else if (opcao == 4) {
                airbnb.listarReservasDoHospede(hospede);
                airbnb.cancelarReserva(hospede, lerNumero("Número da reserva: "));
            }
        } while (opcao != 0);
    }

    private static void cadastrarImovel(Anfitriao anfitriao) {
        int tipo = lerNumero("1-Casa  2-Apartamento: ");
        String titulo = lerTexto("Título: ");
        double diaria = Double.parseDouble(lerTexto("Valor da diária: "));

        if (tipo == 1) {
            airbnb.cadastrarImovel(new Casa(titulo, diaria, anfitriao));
        } else {
            airbnb.cadastrarImovel(new Apartamento(titulo, diaria, anfitriao));
        }
        System.out.println("Imóvel cadastrado.");
    }

    private static String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return scanner.nextLine();
    }

    private static int lerNumero(String pergunta) {
        return Integer.parseInt(lerTexto(pergunta));
    }
}
