import java.time.LocalDateTime;
import java.util.Scanner;
 
public class Main {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
        SistemaEventos sistema = new SistemaEventos();
 
        sistema.getEventos().addAll(ArquivoUtil.carregarEventos());
 
        Usuario usuario = new Usuario(
                "Ione Marangoni",
                "ione@email.com",
                "São Vicente"
        );
 
        if (sistema.getEventos().isEmpty()) {
 
            sistema.adicionarEvento(new Evento(
                    "Show de Rock",
                    "Av. Presidente Wilson, São Vicente",
                    Categoria.SHOW,
                    LocalDateTime.now().plusDays(2),
                    "Grande show com bandas locais."
            ));
 
            sistema.adicionarEvento(new Evento(
                    "Corrida de Rua",
                    "Orla da Praia, São Vicente",
                    Categoria.ESPORTIVO,
                    LocalDateTime.now(),
                    "Evento esportivo aberto ao público."
            ));
 
            sistema.adicionarEvento(new Evento(
                    "Festival Cultural",
                    "Praça Central, São Vicente",
                    Categoria.CULTURAL,
                    LocalDateTime.now().minusDays(3),
                    "Apresentações culturais e gastronômicas."
            ));
        }
 
        int opcao;
 
        do {
            System.out.println("\n1 - Listar eventos");
            System.out.println("2 - Participar de evento");
            System.out.println("3 - Cancelar participação");
            System.out.println("4 - Ver meus eventos");
            System.out.println("5 - Ordenar por horário");
            System.out.println("6 - Eventos acontecendo agora");
            System.out.println("7 - Eventos já ocorridos");
            System.out.println("8 - Salvar");
            System.out.println("0 - Sair");
 
            opcao = sc.nextInt();
            sc.nextLine();
 
            switch (opcao) {
 
                case 1:
                    sistema.listarEventos();
                    break;
 
                case 2:
                    sistema.listarEventos();
                    System.out.print("Escolha o índice: ");
                    int i = sc.nextInt();
                    usuario.confirmarEvento(sistema.getEventos().get(i));
                    break;
 
                case 3:
                    sistema.listarEventos();
                    System.out.print("Escolha o índice: ");
                    int r = sc.nextInt();
                    usuario.cancelarEvento(sistema.getEventos().get(r));
                    break;
 
                case 4:
                    usuario.listarEventosConfirmados();
                    break;
 
                case 5:
                    sistema.ordenarPorHorario();
                    break;
 
                case 6:
                    sistema.eventosOcorrendoAgora(usuario.getCidade());
                    break;
 
                case 7:
                    sistema.eventosPassados();
                    break;
 
                case 8:
                    ArquivoUtil.salvarEventos(sistema.getEventos());
                    break;
            }
 
        } while (opcao != 0);
 
        sc.close();
    }
}
