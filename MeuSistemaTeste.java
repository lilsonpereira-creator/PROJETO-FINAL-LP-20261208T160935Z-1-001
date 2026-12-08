package MeuSistemaReflorestamento;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MeuSistemaTeste {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        SistemaReflorestamento sistema = new GerenciadorSistemaReflorestamento();

        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();

            try {
                System.out.print("Escolha uma opção: ");
                opcao = leitor.nextInt();
                leitor.nextLine();

                switch (opcao) {
                    case 1:
                        try {
                            sistema.cadastrarProjeto(leitor);
                            System.out.println("Projeto cadastrado com sucesso!");
                        } catch (CadastrojaExistenteException e) {
                            System.err.println("Erro ao cadastrar projeto: " + e.getMessage());
                        }
                        break;

                    case 2:
                        System.out.print("O termo de voluntariado foi assinado? (true/false): ");
                        boolean termoAssinado = leitor.nextBoolean();
                        leitor.nextLine();
                        try {
                            sistema.cadastrarVoluntario(leitor, termoAssinado);
                            System.out.println("Voluntário cadastrado com sucesso!");
                        } catch (CadastrojaExistenteException e) {
                            System.err.println("Erro ao cadastrar voluntário: " + e.getMessage());
                        }
                        break;

                    case 3:
                        try {
                            sistema.cadastrarEspeciesNativas(leitor);
                            System.out.println("Espécie nativa cadastrada com sucesso!");
                        } catch (CadastrojaExistenteException | RecusarEspecieNaoNativaException e) {

                            System.err.println("Erro no cadastro da espécie: " + e.getMessage());
                        }
                        break;

                    case 4:
                        sistema.listarProjeto();
                        break;

                    case 5:
                        sistema.listarEspeciesNativas();

                        break;

                    case 6:
                        sistema.listarVoluntarios();
                        break;

                    case 7:
                        sistema.editarCadastro(leitor);
                        break;

                    case 8:
                        sistema.excluirCadastro(leitor);
                        break;
                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;

                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                        break;
                }
            } catch (InputMismatchException e) {

                System.err.println("Entrada inválida! Por favor, digite apenas números.");
                leitor.nextLine();
            } catch (Exception e) {

                System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
            }

            System.out.println();
        }

        leitor.close();
    }

    private static void exibirMenu() {
        System.out.println("=== SISTEMA DE REFLORESTAMENTO ===");
        System.out.println("1. Cadastrar Projeto");
        System.out.println("2. Cadastrar Voluntário");
        System.out.println("3. Cadastrar Espécies Nativas");
        System.out.println("4. Listar Projetos");
        System.out.println("5. Listar Espécies Nativas");
        System.out.println("6. Listar Voluntários");
        System.out.println("7. Editar Cadastro (Geral)");
        System.out.println("8.Excluir Cadastro ");
        System.out.println("0. Sair");
    }
}

