package MeuSistemaReflorestamento;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class MetodologiaDeTrabalho {
    private LocalDate dataDeInicioDoProjeto;
    private int quantDeMudas;
    private boolean areaPreparada;
    private double areaTotalAReflorestar;
    private double areaTotalMudas;
    private List<EquipeDeVoluntariosEmProjetos> voluntarios;

    public MetodologiaDeTrabalho(LocalDate dataDeInicioDoProjeto, int quantDeMudas, boolean areaPreparada, double areaTotalAReflorestar, double areaTotalMudas, List<EquipeDeVoluntariosEmProjetos> voluntarios) {
        this.dataDeInicioDoProjeto = dataDeInicioDoProjeto;
        this.quantDeMudas = quantDeMudas;
        this.areaPreparada = areaPreparada;
        this.areaTotalAReflorestar = areaTotalAReflorestar;
        this.areaTotalMudas = areaTotalMudas;
        this.voluntarios = voluntarios;
    }

    public LocalDate getDataDeInicioDoProjeto() {
        return dataDeInicioDoProjeto;
    }

    public void setDataDeInicioDoProjeto(LocalDate dataDeInicioDoProjeto) {
        this.dataDeInicioDoProjeto = dataDeInicioDoProjeto;
    }

    public int getQuantDeMudas() {
        return quantDeMudas;
    }

    public void setQuantDeMudas(int quantDeMudas) {
        this.quantDeMudas = quantDeMudas;
    }

    public boolean isAreaPreparada() {
        return areaPreparada;
    }

    public void setAreaPreparada(boolean areaPreparada) {
        this.areaPreparada = areaPreparada;
    }

    public double getAreaTotalAReflorestar() {
        return areaTotalAReflorestar;
    }

    public void setAreaTotalAReflorestar(double areaTotalAReflorestar) {
        this.areaTotalAReflorestar = areaTotalAReflorestar;
    }

    public double getAreaTotalMudas() {
        return areaTotalMudas;
    }

    public void setAreaTotalMudas(double areaTotalMudas) {
        this.areaTotalMudas = areaTotalMudas;
    }

    public List<EquipeDeVoluntariosEmProjetos> getVoluntarios() {
        return voluntarios;
    }

    public void setVoluntarios(List<EquipeDeVoluntariosEmProjetos> voluntarios) {
        this.voluntarios = voluntarios;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MetodologiaDeTrabalho that = (MetodologiaDeTrabalho) o;
        return quantDeMudas == that.quantDeMudas && areaPreparada == that.areaPreparada && Double.compare(areaTotalAReflorestar, that.areaTotalAReflorestar) == 0 && Double.compare(areaTotalMudas, that.areaTotalMudas) == 0 && Objects.equals(dataDeInicioDoProjeto, that.dataDeInicioDoProjeto) && Objects.equals(voluntarios, that.voluntarios);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataDeInicioDoProjeto, quantDeMudas, areaPreparada, areaTotalAReflorestar, areaTotalMudas, voluntarios);
    }

    @Override
    public String toString() {
        return " - Metodologia De Trabalho: " +
                "\nData De Inicio Do Projeto: " + dataDeInicioDoProjeto +
                "\nQuantidade De Mudas: " + quantDeMudas +
                "\nArea Preparada? " + areaPreparada +
                "\nArea Total A Reflorestar: " + areaTotalAReflorestar +
                "\nArea Total Prevista De cobertura De Mudas: " + areaTotalMudas +
                "\nVoluntarios: " + voluntarios;
    }
}