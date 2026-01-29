import java.util.Scanner;
import model.Contato;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Agenda agenda = new Agenda();
        String entrada;
        int opcao = -1;

        do {
            // Menu
            System.out.println("\n===============================");
            System.out.println("      AGENDA ELETRONICA");
            System.out.println("===============================");
            System.out.println("1 - Adicionar contato");
            System.out.println("2 - Listar contatos");
            System.out.println("3 - Buscar contato");
            System.out.println("4 - Remover contato");
            System.out.println("5 - Editar contato");
            System.out.println("6 - Buscar por parte do nome");
            System.out.println("0 - Sair");
            System.out.println("===============================");
            System.out.print("Escolha uma opcao: ");

            entrada = scanner.nextLine();

            // Tratamento de entrada inválida
            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Opcao invalida! Digite um numero de 0 a 6.");
                continue; // volta pro início do loop
            }

            // Executa opção
            switch(opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = Agenda.lerNomeValido(scanner);
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    Contato contato = new Contato(nome, telefone, email);
                    if (agenda.adicionarContato(contato)){
                     System.out.println("Contato " + contato.getNome() + " adicionado com sucesso!");
                    }
                    break;
                case 2:
                    agenda.listarContatos();
                    break;
                case 3:
                    System.out.print("Nome do contato para buscar: ");
                    String nomeBusca = scanner.nextLine();
                    agenda.buscarContato(nomeBusca);
                    break;
                case 4:
                    System.out.print("Nome do contato para remover: ");
                    String nomeRemover = scanner.nextLine();
                    agenda.removerContato(nomeRemover);
                    break;
                case 5:
                    System.out.print("Nome do contato para editar: ");
                    String nomeEditar = Agenda.lerNomeValido(scanner);
                    System.out.print("Novo telefone: ");
                    String novoTelefone = scanner.nextLine();
                    System.out.print("Novo email: ");
                    String novoEmail = scanner.nextLine();
                    agenda.editarContato(nomeEditar, novoTelefone, novoEmail);
                    break;
                case 6:
                    System.out.print("Digite parte do nome para buscar: ");
                    String trecho = scanner.nextLine();
                    agenda.buscarPorParteDoNome(trecho);
                    break;
                case 0:
                    System.out.println("Saindo da agenda...");
                    break;
                default:
                    System.out.println("Opcao invalida! Digite um numero de 0 a 6.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}