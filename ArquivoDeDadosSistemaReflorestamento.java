package MeuSistemaReflorestamento;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ArquivoDeDadosSistemaReflorestamento {
    private static final String ARQUIVO_VOLUNTARIOS = "voluntarios.txt";
    private static final String ARQUIVO_ESPECIES = "especies.txt";
    private static final String ARQUIVO_PROJETOS = "projetos.txt";
    private static final String SEPARADOR = "###";

    public void salvarVoluntarios(ArrayList<Voluntarios> listaVoluntarios) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_VOLUNTARIOS))) {
            for (Voluntarios v : listaVoluntarios) {
                writer.write(v.getNome() + SEPARADOR +
                        v.getCpf() + SEPARADOR +
                        v.getMatricula() + SEPARADOR +
                        v.isTermoVoluntariadoAssinado());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar voluntários no arquivo: " + e.getMessage());
        }
    }

    public ArrayList<Voluntarios> carregarVoluntarios() {
        ArrayList<Voluntarios> lista = new ArrayList<>();
        File arquivo = new File(ARQUIVO_VOLUNTARIOS);
        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linha.split(SEPARADOR);
                if (partes.length == 4) {
                    String nome = partes[0];
                    String cpf = partes[1];
                    String matricula = partes[2];
                    boolean termo = Boolean.parseBoolean(partes[3]);
                    lista.add(new Voluntarios(nome, cpf, matricula, termo));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler voluntários do arquivo: " + e.getMessage());
        }
        return lista;
    }

    public void salvarEspecies(ArrayList<PlantaEspecieNativa> listaEspecies) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_ESPECIES))) {
            for (PlantaEspecieNativa p : listaEspecies) {
                writer.write(p.getNomePopular() + SEPARADOR +
                        p.getNomeCientifico() + SEPARADOR +
                        p.getBioma() + SEPARADOR +
                        p.getNativaLocal());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar espécies no arquivo: " + e.getMessage());
        }
    }

    public ArrayList<PlantaEspecieNativa> carregarEspecies() {
        ArrayList<PlantaEspecieNativa> lista = new ArrayList<>();
        File arquivo = new File(ARQUIVO_ESPECIES);
        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linha.split(SEPARADOR);
                if (partes.length == 4) {
                    String nomePopular = partes[0];
                    String nomeCientifico = partes[1];
                    String bioma = partes[2];
                    String nativaLocal = partes[3];
                    lista.add(new PlantaEspecieNativa(nomePopular, nomeCientifico, bioma, nativaLocal));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler espécies do arquivo: " + e.getMessage());
        }
        return lista;
    }

    public void salvarProjetos(ArrayList<Projeto> listaProjetos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_PROJETOS))) {
            for (Projeto p : listaProjetos) {
                MetodologiaDeTrabalho m = p.getMetodoDeTrabalho();
                StringBuilder voluntariosTexto = new StringBuilder();

                if (m.getVoluntarios() != null && !m.getVoluntarios().isEmpty()) {
                    for (int i = 0; i < m.getVoluntarios().size(); i++) {
                        EquipeDeVoluntariosEmProjetos eq = m.getVoluntarios().get(i);
                        voluntariosTexto.append(eq.getNome()).append("@@")
                                .append(eq.getCpf()).append("@@")
                                .append(eq.getMatricula()).append("@@")
                                .append(eq.isTermoVoluntariadoAssinado());
                        if (i < m.getVoluntarios().size() - 1) {
                            voluntariosTexto.append("&&");
                        }
                    }
                } else {
                    voluntariosTexto.append("SEM_VOLUNTARIOS");
                }

                writer.write(p.getCodigoIdProjeto() + SEPARADOR +
                        p.getNomeDoProjeto() + SEPARADOR +
                        p.getCoordenador() + SEPARADOR +
                        p.getNumeroEditalProEx() + SEPARADOR +
                        p.getProtocoloART() + SEPARADOR +
                        p.getBioma() + SEPARADOR +
                        m.getDataDeInicioDoProjeto().toString() + SEPARADOR +
                        m.getQuantDeMudas() + SEPARADOR +
                        m.isAreaPreparada() + SEPARADOR +
                        m.getAreaTotalAReflorestar() + SEPARADOR +
                        m.getAreaTotalMudas() + SEPARADOR +
                        voluntariosTexto.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar projetos no arquivo: " + e.getMessage());
        }
    }

    public ArrayList<Projeto> carregarProjetos() {
        ArrayList<Projeto> lista = new ArrayList<>();
        File arquivo = new File(ARQUIVO_PROJETOS);
        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linha.split(SEPARADOR);
                if (partes.length == 12) {
                    String codigoIdProjeto = partes[0];
                    String nomeDoProjeto = partes[1];
                    String coordenador = partes[2];
                    String numeroEditalProEx = partes[3];
                    String protocoloART = partes[4];
                    String bioma = partes[5];
                    LocalDate dataInicio = LocalDate.parse(partes[6]);
                    int quantDeMudas = Integer.parseInt(partes[7]);
                    boolean areaPreparada = Boolean.parseBoolean(partes[8]);
                    double areaTotalAReflorestar = Double.parseDouble(partes[9]);
                    double areaTotalMudas = Double.parseDouble(partes[10]);

                    List<EquipeDeVoluntariosEmProjetos> listaEquipe = null;
                    if (!partes[11].equals("SEM_VOLUNTARIOS")) {
                        listaEquipe = new ArrayList<>();
                        String[] voluntariosSeparados = partes[11].split("&&");
                        for (String vStr : voluntariosSeparados) {
                            String[] dadosVol = vStr.split("@@");
                            if (dadosVol.length == 4) {
                                listaEquipe.add(new EquipeDeVoluntariosEmProjetos(
                                        dadosVol[0],
                                        dadosVol[1],
                                        dadosVol[2],
                                        Boolean.parseBoolean(dadosVol[3])
                                ));
                            }
                        }
                    }

                    MetodologiaDeTrabalho metodologia = new MetodologiaDeTrabalho(
                            dataInicio,
                            quantDeMudas,
                            areaPreparada,
                            areaTotalAReflorestar,
                            areaTotalMudas,
                            listaEquipe
                    );

                    Projeto projeto = new Projeto(
                            codigoIdProjeto,
                            nomeDoProjeto,
                            coordenador,
                            numeroEditalProEx,
                            protocoloART,
                            bioma,
                            metodologia
                    );
                    lista.add(projeto);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler projetos do arquivo: " + e.getMessage());
        }
        return lista;
    }
}

