import java.util.ArrayList;
import model.Contato;
import java.util.Collections;
import java.util.Scanner;

public class Agenda { 

    ArrayList<Contato> contatos = new ArrayList<>();

    public boolean adicionarContato(Contato contato) {
        for (Contato c : contatos){
            if (c.getNome().equalsIgnoreCase(contato.getNome())){
                System.out.println("Ja existe um contato com esse nome.");
                return false; 
            }
        }
        contatos.add(contato);
        return true;
    }
       
    public void editarContato(String nome, String novoTelefone, String novoEmail){
        for (Contato c : contatos) {
            if(c.getNome().equalsIgnoreCase(nome)){
                c.setTelefone(novoTelefone);
                c.setEmail(novoEmail);
                System.out.println("Contato " + c.getNome() + " atualizado com sucesso!");
                return;
            }
        }
        System.out.println("Contato nao encontrado.");
    }
    
    public void buscarPorParteDoNome(String trecho){
        boolean encontrado = false;

        for (Contato c : contatos){
            if (c.getNome().toLowerCase().contains(trecho.toLowerCase())) {
                System.out.println( "Nome: " + c.getNome() + " | Telefone: " + c.getTelefone() + " | Email: " + c.getEmail());
                encontrado = true;
            }
        }
        if (!encontrado){
            System.out.println("Nenhum contato encontrado.");
        }
    }

    public void listarContatos() {
         if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
            return;
         }

         Collections.sort(contatos,
            (c1, c2) -> c1.getNome().compareToIgnoreCase(c2.getNome())
         );

         System.out.println("\n--- Lista de Contatos ---");
         for (Contato c : contatos) {
            System.out.println("Nome: " + c.getNome() + " | Telefone: " + c.getTelefone() + " | Email: " + c.getEmail());
         }
         System.out.println("=========================");
    }
    
    public void buscarContato(String nome) {
        boolean encontrado = false;

         for (Contato c : contatos) {
             if (c.getNome().equalsIgnoreCase(nome)) {
                System.out.println("Encontrado -> Nome: " + c.getNome() + " | Telefone: " + c.getTelefone() + " | Email: " + c.getEmail());
                encontrado = true;
             }
         }

         if (!encontrado) {
            System.out.println("Contato nao encontrado.");
         }
    }

    public static String lerNomeValido(Scanner scanner) {
        String nome;
        while (true) {
            nome = scanner.nextLine().trim(); 
            if (nome.matches("[a-zA-ZáéíóúÁÉÍÓÚçÇ ]+")) {
                break;
            } else {
                System.out.println("Nome invalido! Digite apenas letras.");
                System.out.print("Digite o nome novamente: ");
            }
        }
        return nome;
    }

    public void removerContato(String nome) {
        for (int i = 0; i < contatos.size(); i++) {
            if (contatos.get(i).getNome().equalsIgnoreCase(nome)) {
                String nomeRemovido = contatos.get(i).getNome();
                contatos.remove(i);
                System.out.println("Contato " + nomeRemovido + " removido com sucesso!");
                return;
            }
        }
        System.out.println("Contato nao encontrado.");
        }
    } 