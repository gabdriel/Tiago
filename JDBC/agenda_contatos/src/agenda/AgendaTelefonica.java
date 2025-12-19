package agenda;

import java.util.ArrayList;
import java.util.Scanner;

class Contato {
    String nome;
    String numero;
    String cidade;
    String uf;

    public Contato(String nome, String numero, String cidade, String uf) {
        this.nome = nome;
        this.numero = numero;
        this.cidade = cidade;
        this.uf = uf;
    }
}

public class AgendaTelefonica {

    static Scanner scanner = new Scanner(System.in);
    static ContatoDAO dao = new ContatoDAO();

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n==== TELA 1 ====");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    telaCadastro();
                    break;
                case 2:
                    telaListagem();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // ===================== TELA 2 - CADASTRO =====================
    static void telaCadastro() {
        System.out.println("\n==== TELA 2 - CADASTRO ====");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Número: ");
        String numero = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.print("UF: ");
        String uf = scanner.nextLine();

        System.out.println("\n==== TELA 2 - OPÇÕES ====");
        System.out.println("1. Salvar");
        System.out.println("2. Cancelar");
        System.out.println("3. Editar");
        System.out.print("Escolha: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        if (opcao == 1) {
            // Chamada para o banco de dados
            dao.salvar(new Contato(nome, numero, cidade, uf));
        }
        else if (opcao == 2) {
            System.out.println("Cadastro cancelado!");
        }
        else if (opcao == 3) {
            telaCadastro();
        }
        else {
            System.out.println("Opção inválida!");
        }
    }

    // ===================== TELA 3 - LISTAGEM =====================
    static void telaListagem() {
        System.out.println("\n==== TELA 3 ====");
        System.out.print("1. Todos ");
        System.out.println("2. Por UF ");
        System.out.println("Escolha: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        if (opcao == 1) {
            listarTodos();
        }
        else if (opcao == 2) {
            listarPorUF();
        }
        else {
            System.out.println("Opção inválida!");
        }
    }

    // ===================== TELA 4 - LISTAR TODOS =====================
    static void listarTodos() {
        System.out.println("\n==== TELA 4 - TODOS OS CONTATOS ====");

        ArrayList<Contato> contatos = dao.listarTodos();

        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        for (Contato c : contatos) {
            System.out.println("Nome: " + c.nome);
            System.out.println("Número: " + c.numero);
            System.out.println("Cidade: " + c.cidade);
            System.out.println("UF: " + c.uf);
            System.out.println("--------------------------");
        }
    }

    // ===================== TELA 5 - LISTAR POR UF =====================
    static void listarPorUF() {
        System.out.println("\n==== TELA 5 ====");
        System.out.print("Digite a UF: ");
        String ufBusca = scanner.nextLine();

        ArrayList<Contato> contatosFiltrados = dao.listarPorUF(ufBusca);

        if (contatosFiltrados.isEmpty()) {
            System.out.println("Nenhum contato encontrado para esta UF.");
        } else {
            for (Contato c : contatosFiltrados) {
                System.out.println("Nome: " + c.nome);
                System.out.println("Número: " + c.numero);
                System.out.println("Cidade: " + c.cidade);
                System.out.println("UF: " + c.uf);
                System.out.println("--------------------------");
            }
        }
    }
}