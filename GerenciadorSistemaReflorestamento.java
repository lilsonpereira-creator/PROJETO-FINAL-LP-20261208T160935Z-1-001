package MeuSistemaReflorestamento;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class GerenciadorSistemaReflorestamento implements SistemaReflorestamento {

    ArquivoDeDadosSistemaReflorestamento arquivoDados = new ArquivoDeDadosSistemaReflorestamento();
    ArrayList<PlantaEspecieNativa> listaPlantaEspecieNativas = arquivoDados.carregarEspecies();
    ArrayList<Voluntarios> listaVoluntarios = arquivoDados.carregarVoluntarios();
    ArrayList<Projeto> listaDeProjetos = arquivoDados.carregarProjetos();
    Random random = new Random();

    @Override
    public void cadastrarProjeto(Scanner leitor) throws CadastrojaExistenteException {

        int numId1 = random.nextInt(100);
        int numId2 = random.nextInt(200);

        System.out.println("Qual o bioma para o projeto de reflorestamento? Digite o número da opção: \n1.AMAZÔNIA" +
                "\n2.MATA ATLÂNTICA \n3.CAATINGA \n4.CERRADO \n5.PANTANAL \n6.PAMPA");
        int opcao;
        String bioma = null;
        String numId = null;
        do {
            opcao = leitor.nextInt();
            switch (opcao) {
                case 1:
                    bioma = "AMAZÔNIA";
                    numId = "AMZ";
                    break;
                case 2:
                    bioma = "MATA ATLÂNTICA";
                    numId = "MTA";
                    break;
                case 3:
                    bioma = "CAATINGA";
                    numId = "CAG";
                    break;
                case 4:
                    bioma = "CERRADO";
                    numId = "CED";
                    break;
                case 5:
                    bioma = "PANTANAL";
                    numId = "PAT";
                    break;
                case 6:
                    bioma = "PAMPA";
                    numId = "PPA";
                    break;
                default:
                    System.out.println("Opção inválida. Digite um número entre 1 e 6.");
            }
        } while (opcao < 1 || opcao > 6);

        String codigoIdProjeto = numId + "-" + "0" + numId1 + "-" + "01" + numId2;
        leitor.nextLine();

        System.out.println("Digite o nome do projeto: ");
        String nomeDoProjeto = leitor.nextLine();
        System.out.println("Digite o nome do coordenador do projeto: ");
        String coordenador = leitor.nextLine();
        System.out.println("Digite o número do edital do ProEx");
        String numeroEditalProEx = leitor.nextLine();
        System.out.println("Digite o número de protocola da autorização ART: ");
        String protocoloArt = leitor.nextLine();
        LocalDate dataDeInicioDoProjeto = LocalDate.now();
        System.out.println("Digite a quantidade de mudas para o reflorestamento: ");
        int quantDeMudas = leitor.nextInt();
        leitor.nextLine();
        System.out.println("A área que será reflorestada já recebeu todo preparo? Digite Sim ou Não");
        String resposta = leitor.nextLine();
        boolean areaPreparada = false;
        if (resposta.equalsIgnoreCase("sim")) {
            areaPreparada = true;
        }
        double areaTotalAReflorestar = calcularAreaResflorestamento(leitor);
        double areaTotalMudas = calcularDistanciaEntreMudas(leitor, quantDeMudas);
        while (areaTotalMudas > areaTotalAReflorestar) {
            System.out.println("Foi colocada uma quantidade de mudas a serem plantadas que é maior do que a área a ser reflorestada. É preciso refazer os cálculos.");
            areaTotalMudas = calcularDistanciaEntreMudas(leitor, quantDeMudas);
        }
        System.out.println("O projeto já tem uma equipe de voluntários? Digite Sim ou Não?");
        String resposta2 = leitor.nextLine();
        List<EquipeDeVoluntariosEmProjetos> listaNomes = null;
        if (resposta2.equalsIgnoreCase("sim")) {
            listaNomes = cadastrarVoluntarioEmProjeto(leitor, listaVoluntarios);
        }

        MetodologiaDeTrabalho metodologia = new MetodologiaDeTrabalho(dataDeInicioDoProjeto, quantDeMudas, areaPreparada, areaTotalAReflorestar, areaTotalMudas, listaNomes);
        Projeto novoProjeto = new Projeto(codigoIdProjeto, nomeDoProjeto, coordenador, numeroEditalProEx, protocoloArt, bioma, metodologia);
        listaDeProjetos.add(novoProjeto);
        arquivoDados.salvarProjetos(listaDeProjetos);
    }

    @Override
    public double calcularAreaResflorestamento(Scanner leitor) {
        System.out.println("Digite a largura da área a ser reflorestada(somente o número, por exemplo: 543.5): ");
        double largura = Double.parseDouble(leitor.next().replace(",", "."));
        System.out.println("Digite o comprimento da área a ser reflorestada(somente o número, por exemplo: 752.9): ");
        double comprimento = Double.parseDouble(leitor.next().replace(",", "."));
        double areaTotal = largura * comprimento;
        System.out.println("Anote a área total a ser reflorestada: ");
        System.out.printf("%.2f Metros quadrados.\n", areaTotal);
        return areaTotal;
    }

    @Override
    public double calcularDistanciaEntreMudas(Scanner leitor, int quantMudas) {
        System.out.println("\nDigite o espaçamento em metros entre uma muda e outra (por exemplo: 1.5)");
        double espacoMudas = Double.parseDouble(leitor.next().replace(",", "."));
        leitor.nextLine();
        double areaTotalDeReplantio = quantMudas * espacoMudas;
        System.out.println("Anote a área total de mudas: ");
        System.out.printf("%.2f Metros quadrados.\n", areaTotalDeReplantio);
        return areaTotalDeReplantio;
    }

    @Override
    public void cadastrarVoluntario(Scanner leitor, boolean termoVoluntariadoAssinado) throws CadastrojaExistenteException {
        System.out.println("Digite o CPF do voluntário: ");
        String cpf = leitor.nextLine();
        for (Voluntarios v : listaVoluntarios) {
            if (v.getCpf().equals(cpf)) {
                throw new CadastrojaExistenteException("Esse voluntário já está cadastrado!");
            }
        }
        System.out.println("Digite o nome completo do voluntário: ");
        String nome = leitor.nextLine();
        System.out.println("Digite a matrícula do voluntario: ");
        String matricula = leitor.nextLine();
        Voluntarios novoVoluntario = new Voluntarios(nome, cpf, matricula, termoVoluntariadoAssinado);
        listaVoluntarios.add(novoVoluntario);
        arquivoDados.salvarVoluntarios(listaVoluntarios);
    }

    @Override
    public ArrayList<EquipeDeVoluntariosEmProjetos> cadastrarVoluntarioEmProjeto(Scanner leitor, ArrayList<Voluntarios> listaVoluntarios) {

        ArrayList<EquipeDeVoluntariosEmProjetos> novaListaNomes = new ArrayList<>();
        boolean continuar = true;

        while (continuar) {
            System.out.println("Digite o CPF do voluntário: ");
            String cpf = leitor.nextLine();
            Voluntarios voluntarioExistente = null;
            for (Voluntarios v : listaVoluntarios) {
                if (v.getCpf().equals(cpf)) {
                    voluntarioExistente = v;
                    break;
                }
            }
            if (voluntarioExistente != null) {
                System.out.println("O CPF: " + cpf + " Já está cadastrado no sistema. Deseja adicioná-lo agora na lista de voluntários deste projeto? Digite Sim ou Não");
                if (leitor.nextLine().equalsIgnoreCase("Sim")) {
                    System.out.println("O voluntário assinou o termo de voluntariado? ");
                    boolean termoAssinado = leitor.nextLine().equalsIgnoreCase("Sim");
                    EquipeDeVoluntariosEmProjetos novoVoluntario = new EquipeDeVoluntariosEmProjetos(voluntarioExistente.getNome(), voluntarioExistente.getCpf(), voluntarioExistente.getMatricula(), termoAssinado);
                    novaListaNomes.add(novoVoluntario);
                }
            } else {
                System.out.println("Digite o nome completo do voluntário: ");
                String nome = leitor.nextLine();
                System.out.println("Digite a matrícula do voluntário: ");
                String matricula = leitor.nextLine();
                System.out.println("O voluntário assinou termo de voluntariado? Digite Sim ou Não ");
                boolean termoVoluntariadoAssinado = leitor.nextLine().equalsIgnoreCase("Sim");
                EquipeDeVoluntariosEmProjetos novoVoluntario = new EquipeDeVoluntariosEmProjetos(nome, cpf, matricula, termoVoluntariadoAssinado);
                novaListaNomes.add(novoVoluntario);
            }
            System.out.println("Deseja encerrar o cadastro de voluntários? Digite Sim ou Não?");
            String encerrar = leitor.nextLine();
            if (encerrar.equalsIgnoreCase("sim")) {
                continuar = false;
            }
        }
        return novaListaNomes;
    }

    @Override
    public void cadastrarEspeciesNativas(Scanner leitor) throws CadastrojaExistenteException, RecusarEspecieNaoNativaException {
        System.out.println("Digite o nome científico da planta ou arbusto: ");
        String nomeCientifico = leitor.nextLine();
        for (PlantaEspecieNativa p : listaPlantaEspecieNativas) {
            if (p.getNomeCientifico().equalsIgnoreCase(nomeCientifico)) {
                throw new CadastrojaExistenteException("Esta espécie já está cadastrada!");
            }
        }
        System.out.println("Digite o nome popular da planta ou arbusto: ");
        String nomePopular = leitor.nextLine();
        System.out.println("Qual o bioma para o projeto de reflorestamento? Digite o número da opção: \n1.AMAZÔNIA" +
                "\n2.MATA ATLÂNTICA \n3.CAATINGA \n4.CERRADO \n5.PANTANAL \n6.PAMPA");
        int opcao;
        String bioma = null;
        do {
            opcao = leitor.nextInt();
            switch (opcao) {
                case 1:
                    bioma = "AMAZÔNIA";
                    break;
                case 2:
                    bioma = "MATA ATLÂNTICA";
                    break;
                case 3:
                    bioma = "CAATINGA";
                    break;
                case 4:
                    bioma = "CERRADO";
                    break;
                case 5:
                    bioma = "PANTANAL";
                    break;
                case 6:
                    bioma = "PAMPA";
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao < 1 || opcao > 6);
        leitor.nextLine();

        System.out.println("Essa espécie é nativa desse bioma? Digite Sim ou Não ");
        String esp = leitor.nextLine();
        if (esp.equalsIgnoreCase("não") || esp.equalsIgnoreCase("nao")) {
            throw new RecusarEspecieNaoNativaException("Espécies não nativas não podem ser cadastradas em biomas dos quais elas não pertencem.");
        }

        PlantaEspecieNativa novaPlanta = new PlantaEspecieNativa(nomePopular, nomeCientifico, bioma, esp);
        listaPlantaEspecieNativas.add(novaPlanta);
        arquivoDados.salvarEspecies(listaPlantaEspecieNativas);
    }

    @Override
    public void listarProjeto() {
        if (listaDeProjetos.isEmpty()) {
            System.out.println("Não há projetos cadastrados.");
            return;
        }

        for (Projeto p : listaDeProjetos) {
            System.out.println(p);
        }
    }

    @Override
    public void listarEspeciesNativas() {
        if (listaPlantaEspecieNativas.isEmpty()) {
            System.out.println("Não há plantas ou arbustos cadastrados.");
            return;
        }
        for (PlantaEspecieNativa p : listaPlantaEspecieNativas) {
            System.out.println(p);
        }
    }

    @Override
    public void listarVoluntarios() {
        if (listaVoluntarios.isEmpty()) {
            System.out.println("Lista vazia ");
            return;
        }
        for (Voluntarios v : listaVoluntarios) {
            System.out.println(v);
        }
    }

    @Override
    public void editarCadastro(Scanner leitor) {
        System.out.println("Qual cadastro deseja editar:" +
                " \n1.Projeto " +
                "\n2.Cadastro de Voluntário " +
                "\n3.Planta ou arbusto nativo");
        int opcao = leitor.nextInt();
        leitor.nextLine();
        switch (opcao) {
            case 1:
                System.out.println("Digite o ID do projeto: ");
                String id = leitor.nextLine();
                Projeto projetoProcurado = null;
                for (Projeto p : listaDeProjetos) {
                    if (p.getCodigoIdProjeto().equalsIgnoreCase(id)) {
                        projetoProcurado = p;
                        break;
                    }
                }
                if (projetoProcurado == null) {
                    System.out.println("Nenhum projeto foi encontrado com esse ID.");
                    break;
                } else {
                    editarCadastroProjeto(leitor, projetoProcurado, id);
                    arquivoDados.salvarProjetos(listaDeProjetos);
                    break;
                }
            case 2:
                System.out.println("Digite o CPF do voluntário: ");
                String cpf = leitor.nextLine();
                Voluntarios voluntarioProcurado = null;
                for (Voluntarios v : listaVoluntarios) {
                    if (v.getCpf().equals(cpf)) {
                        voluntarioProcurado = v;
                        break;
                    }
                }
                if (voluntarioProcurado == null) {
                    System.out.println("Nenhum voluntário foi encontrado com esse CPF.");
                    break;
                } else {
                    editarCadastroVoluntario(leitor, listaVoluntarios);
                    arquivoDados.salvarVoluntarios(listaVoluntarios);
                    break;
                }
            case 3:
                System.out.println("Digite o nome científico da planta ou arbusto: ");
                String nomeCientificoProcurado = leitor.nextLine();
                PlantaEspecieNativa plantaProcurada = null;
                for (PlantaEspecieNativa p : listaPlantaEspecieNativas) {
                    if (p.getNomeCientifico().equalsIgnoreCase(nomeCientificoProcurado)) {
                        plantaProcurada = p;
                        break;
                    }
                }
                if (plantaProcurada == null) {
                    System.out.println("Nenhuma planta ou arbusto foi encontrado com esse nome científico.");
                    break;
                } else {
                    editarCadastroEspeciesNativas(leitor, plantaProcurada, nomeCientificoProcurado);
                    arquivoDados.salvarEspecies(listaPlantaEspecieNativas);
                    break;
                }
            default:
                System.out.println("Opção inválida.");
        }
    }

    @Override
    public void editarCadastroProjeto(Scanner leitor, Projeto projetoCitado, String codigoIdProjeto) {
        System.out.println("Digite o número corresponde ao dado que quer modificar: " +
                "\n1. Nome do Projeto " +
                "\n2. Coordenador do Projeto " +
                "\n3. Número do Edital do ProEx " +
                "\n4. Número do protocolo do ART " +
                "\n5. Bioma do projeto " +
                "\n6. Quantidade de mudas do projeto " +
                "\n7. Algum dado de voluntário do projeto ");
        int opcao = leitor.nextInt();
        leitor.nextLine();
        if (opcao == 1) {
            System.out.println("Digite um novo nome para o projeto: ");
            String nome = leitor.nextLine();
            projetoCitado.setNomeDoProjeto(nome);
        } else if (opcao == 2) {
            System.out.println("Digite o novo do Coordenador do projeto: ");
            String nomeCoordenador = leitor.nextLine();
            projetoCitado.setCoordenador(nomeCoordenador);
        } else if (opcao == 3) {
            System.out.println("Digite o novo número do Edital do ProEx: ");
            String nomeEdital = leitor.nextLine();
            projetoCitado.setNumeroEditalProEx(nomeEdital);
        } else if (opcao == 4) {
            System.out.println("Digite o novo número do protocolo do ART");
            String nomeArt = leitor.nextLine();
            projetoCitado.setProtocoloART(nomeArt);
        } else if (opcao == 5) {
            System.out.println("Digite o novo nome do Bioma para esse projeto: ");
            String nomeBioma = leitor.nextLine();
            projetoCitado.setBioma(nomeBioma);
        } else if (opcao == 6) {
            boolean continuar = true;
            while (continuar) {
                System.out.println("Digite a nova quantidade de mudas: ");
                int quantidadeMudas = leitor.nextInt();
                leitor.nextLine();
                if (quantidadeMudas > projetoCitado.getMetodoDeTrabalho().getQuantDeMudas()) {
                    System.out.println("Esta quantidade de mudas ultrapassa o limite calculado anteriormente sobre" +
                            " a capacidade que a area desmatada comporta. Deseja continuar com essa quantidade? Digite sim ou não.");
                    if (leitor.nextLine().equalsIgnoreCase("Sim")) {
                        projetoCitado.getMetodoDeTrabalho().setQuantDeMudas(quantidadeMudas);
                        continuar = false;
                    }
                } else {
                    projetoCitado.getMetodoDeTrabalho().setQuantDeMudas(quantidadeMudas);
                    continuar = false;
                }
            }
        } else if (opcao == 7) {
            System.out.println("Digite qual dado do voluntário deseja alterar: \n1. Nome \n2. CPF \n3. Matrícula");
            int opcaoAlterar = leitor.nextInt();
            leitor.nextLine();
            System.out.println("Digite o CPF atual do voluntário: ");
            String cpfProcurado = leitor.nextLine();
            if (opcaoAlterar == 1) {
                System.out.println("Digite o novo nome completo do voluntário: ");
                String nomeCompleto = leitor.nextLine();
                for (Projeto p : listaDeProjetos) {
                    if (p.getMetodoDeTrabalho().getVoluntarios() != null) {
                        for (EquipeDeVoluntariosEmProjetos v : p.getMetodoDeTrabalho().getVoluntarios()) {
                            if (v.getCpf().equals(cpfProcurado)) {
                                v.setNome(nomeCompleto);
                                return;
                            }
                        }
                    }
                }
            } else if (opcaoAlterar == 2) {
                System.out.println("Digite o novo número de CPF desse voluntário: ");
                String novoCPF = leitor.nextLine();
                for (Projeto p : listaDeProjetos) {
                    if (p.getMetodoDeTrabalho().getVoluntarios() != null) {
                        for (EquipeDeVoluntariosEmProjetos v : p.getMetodoDeTrabalho().getVoluntarios()) {
                            if (v.getCpf().equals(cpfProcurado)) {
                                v.setCpf(novoCPF);
                                return;
                            }
                        }
                    }
                }
            } else if (opcaoAlterar == 3) {
                System.out.println("Digite a nova matrícula desse voluntário: ");
                String novaMatricula = leitor.nextLine();
                for (Projeto p : listaDeProjetos) {
                    if (p.getMetodoDeTrabalho().getVoluntarios() != null) {
                        for (EquipeDeVoluntariosEmProjetos v : p.getMetodoDeTrabalho().getVoluntarios()) {
                            if (v.getCpf().equals(cpfProcurado)) {
                                v.setMatricula(novaMatricula);
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void editarCadastroVoluntario(Scanner leitor, ArrayList<Voluntarios> listaVoluntarios) {
        System.out.println("Digite o CPF do voluntario que deseja alterar os dados: ");
        String cpfProcurado = leitor.nextLine();
        Voluntarios voluntarioProcurado = null;
        for (Voluntarios v : listaVoluntarios) {
            if (v.getCpf().equals(cpfProcurado)) {
                voluntarioProcurado = v;
                break;
            }
        }
        if (voluntarioProcurado != null) {
            System.out.println("Digite o número da opção que deseja modificar: \n1. Nome do voluntário " +
                    "\n2. CPF \n3. Matrícula ");
            int opcaoModificar = leitor.nextInt();
            leitor.nextLine();
            switch (opcaoModificar) {
                case 1:
                    System.out.println("Digite o novo nome completo para o voluntário: ");
                    String nomeCompleto = leitor.nextLine();
                    voluntarioProcurado.setNome(nomeCompleto);
                    break;
                case 2:
                    System.out.println("Digite o novo CPF para o voluntário: ");
                    String novoCpf = leitor.nextLine();
                    voluntarioProcurado.setCpf(novoCpf);
                    break;
                case 3:
                    System.out.println("Digite o novo número de matrícula do voluntário: ");
                    String novoMatricula = leitor.nextLine();
                    voluntarioProcurado.setMatricula(novoMatricula);
                    break;
                default:
                    System.out.println("Opção invalida");
            }
        } else {
            System.out.println("Não foi encontrado voluntário com o CPF " + cpfProcurado);
        }
    }

    @Override
    public void editarCadastroEspeciesNativas(Scanner leitor, PlantaEspecieNativa novaPlanta, String nomeCientificoProcurado) {
        System.out.println("Digite o número da opção que deseja alterar os dados: \n1. Nome Popular" +
                " \n2. Nome Científico \n3. Bioma da planta ou arbusto ");
        int opcaoModificar = leitor.nextInt();
        leitor.nextLine();
        switch (opcaoModificar) {
            case 1:
                System.out.println("Digite o novo nome popular dessa especie: ");
                String novoNomePopular = leitor.nextLine();
                for (PlantaEspecieNativa p : listaPlantaEspecieNativas) {
                    if (p.getNomeCientifico().equalsIgnoreCase(nomeCientificoProcurado)) {
                        p.setNomePolular(novoNomePopular);
                        return;
                    }
                }
                break;
            case 2:
                System.out.println("Digite o novo nome científico: ");
                String novoNomeCientifico = leitor.nextLine();
                for (PlantaEspecieNativa p : listaPlantaEspecieNativas) {
                    if (p.getNomeCientifico().equalsIgnoreCase(nomeCientificoProcurado)) {
                        p.setNomeCientifico(novoNomeCientifico);
                        return;
                    }
                }
                break;
            case 3:
                System.out.println("Digite o novo bioma para essa especie de planta ou arbusto: ");
                String novoBioma = leitor.nextLine();
                for (PlantaEspecieNativa p : listaPlantaEspecieNativas) {
                    if (p.getNomeCientifico().equalsIgnoreCase(nomeCientificoProcurado)) {
                        p.setBioma(novoBioma);
                        return;
                    }
                }
                break;
            default:
                System.out.println("Opção invalida");
        }
    }

    @Override
    public void excluirCadastro(Scanner leitor) {
        System.out.println("Digite o número da opção de um cadastro que deseja excluir: \n1. Excluir um projeto" +
                "\n2. Excluir o cadastro de uma planta ou arbusto " +
                "\n3. Excluir o cadastro de um voluntário \n4. Excluir o cadastro de um voluntário de um projeto");
        int opcaoModificar = leitor.nextInt();
        leitor.nextLine();
        switch (opcaoModificar) {
            case 1:
                System.out.println("Digite o código ID do projeto que deseja excluir: ");
                String projetoIdProcurado = leitor.nextLine();
                for (int i = listaDeProjetos.size() - 1; i >= 0; i--) {
                    if (listaDeProjetos.get(i).getCodigoIdProjeto().equalsIgnoreCase(projetoIdProcurado)) {
                        listaDeProjetos.remove(i);
                        arquivoDados.salvarProjetos(listaDeProjetos);
                        System.out.println("Projeto excluído com sucesso.");
                        return;
                    }
                }
                System.out.println("Não existe projeto com esse ID.");
                break;
            case 2:
                System.out.println("Digite o nome científico da planta ou arbusto que deseja excluir: ");
                String nomeCientificoProcurado = leitor.nextLine();
                for (int i = listaPlantaEspecieNativas.size() - 1; i >= 0; i--) {
                    if (listaPlantaEspecieNativas.get(i).getNomeCientifico().equalsIgnoreCase(nomeCientificoProcurado)) {
                        listaPlantaEspecieNativas.remove(i);
                        arquivoDados.salvarEspecies(listaPlantaEspecieNativas);
                        System.out.println("Espécie excluída com sucesso.");
                        return;
                    }
                }
                System.out.println("Não existe planta ou arbusto cadastrado com esse nome científico");
                break;
            case 3:
                System.out.println("Digite o CPF do voluntario que deseja excluir: ");
                String cpfProcurado = leitor.nextLine();
                for (int i = listaVoluntarios.size() - 1; i >= 0; i--) {
                    if (listaVoluntarios.get(i).getCpf().equals(cpfProcurado)) {
                        listaVoluntarios.remove(i);
                        arquivoDados.salvarVoluntarios(listaVoluntarios);
                        System.out.println("Voluntário excluído com sucesso.");
                        return;
                    }
                }
                System.out.println("Não existe cadastro de voluntário com este CPF.");
                break;
            case 4:
                System.out.println("Digite o ID do projeto em que o voluntário foi cadastrado");
                String projetoIdVoluntario = leitor.nextLine();
                System.out.println("Digite o CPF do voluntario que deseja excluir do projeto: ");
                String cpfVoluntarioParaExcluir = leitor.nextLine();
                for (int i = listaDeProjetos.size() - 1; i >= 0; i--) {
                    if (listaDeProjetos.get(i).getCodigoIdProjeto().equalsIgnoreCase(projetoIdVoluntario)) {
                        List<EquipeDeVoluntariosEmProjetos> voluntarios = listaDeProjetos.get(i).getMetodoDeTrabalho().getVoluntarios();
                        if (voluntarios != null) {
                            for (int j = voluntarios.size() - 1; j >= 0; j--) {
                                if (voluntarios.get(j).getCpf().equals(cpfVoluntarioParaExcluir)) {
                                    voluntarios.remove(j);
                                    arquivoDados.salvarProjetos(listaDeProjetos);
                                    System.out.println("Voluntário removido do projeto com sucesso.");
                                    return;
                                }
                            }
                        }
                    }
                }
                System.out.println("Projeto ou voluntário não encontrado.");
                break;
            default:
                System.out.println("Opção invalida.");
        }
    }
}