package MeuSistemaReflorestamento;

import java.util.Objects;

public class PlantaEspecieNativa {

    private String nomePopular;
    private String nomeCientifico;
    private String bioma;
    private String nativaLocal;

    public PlantaEspecieNativa(String nomePolular, String nomeCientifico, String bioma, String nativaLocal) {
        this.nomePopular = nomePolular;
        this.nomeCientifico = nomeCientifico;
        this.bioma = bioma;
        this.nativaLocal = nativaLocal;
    }
    public String getNomePopular() {
        return nomePopular;
    }

    public void setNomePolular(String nomePolular) {
        this.nomePopular = nomePolular;
    }

    public String getNomeCientifico() {
        return nomeCientifico;
    }

    public void setNomeCientifico(String nomeCientifico) {
        this.nomeCientifico = nomeCientifico;
    }

    public String getBioma() {
        return bioma;
    }

    public void setBioma(String bioma) {
        this.bioma = bioma;
    }

    public String getNativaLocal() {
        return nativaLocal;
    }

    public void setNativaLocal(String nativaLocal) {
        this.nativaLocal = nativaLocal;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PlantaEspecieNativa that = (PlantaEspecieNativa) o;
        return Objects.equals(nomePopular, that.nomePopular) && Objects.equals(nomeCientifico, that.nomeCientifico) && Objects.equals(bioma, that.bioma) && Objects.equals(nativaLocal, that.nativaLocal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomePopular, nomeCientifico, bioma, nativaLocal);
    }

    @Override
    public String toString() {
        return "PlantaEspecieNativa{" +
                "nomePopular='" + nomePopular + '\'' +
                ", nomeCientifico='" + nomeCientifico + '\'' +
                ", bioma='" + bioma + '\'' +
                ", nativaLocal='" + nativaLocal + '\'' +
                '}';
    }
}
