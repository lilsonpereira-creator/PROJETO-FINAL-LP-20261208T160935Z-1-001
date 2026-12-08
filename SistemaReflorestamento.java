package MeuSistemaReflorestamento;

import java.util.ArrayList;
import java.util.Scanner;

public interface SistemaReflorestamento {
    public void cadastrarProjeto(Scanner leitor) throws CadastrojaExistenteException;
    public double calcularAreaResflorestamento(Scanner leitor);
    public double calcularDistanciaEntreMudas(Scanner leitor, int quantMudas);
    public void cadastrarVoluntario(Scanner leitor, boolean termoVoluntariadoAssinado) throws CadastrojaExistenteException;
    public ArrayList<EquipeDeVoluntariosEmProjetos> cadastrarVoluntarioEmProjeto(Scanner leitor, ArrayList<Voluntarios> listaVoluntarios);
    public void cadastrarEspeciesNativas(Scanner leitor) throws CadastrojaExistenteException, RecusarEspecieNaoNativaException;
    public void listarProjeto();
    public void listarEspeciesNativas();
    public void listarVoluntarios();
    public void editarCadastro(Scanner leitor);
    public void editarCadastroProjeto(Scanner leitor, Projeto novoProjeto, String codigoIdProjeto);
    public void editarCadastroVoluntario(Scanner leitor,ArrayList<Voluntarios> listaDeVoluntarios);
    public void editarCadastroEspeciesNativas(Scanner leitor, PlantaEspecieNativa novaPlanta, String nomeCientifico);
    public void excluirCadastro(Scanner leitor);

}
