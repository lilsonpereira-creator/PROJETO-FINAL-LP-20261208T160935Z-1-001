package MeuSistemaReflorestamento;
import java.util.Objects;

public class Projeto {
    private String codigoIdProjeto;
    private String nomeDoProjeto;
    private String coordenador;
    private String numeroEditalProEx;
    private String protocoloART;
    private String bioma;
    private MetodologiaDeTrabalho metodoDeTrabalho;

    public Projeto(String codigoIdProjeto, String nomeDoProjeto, String coordenador, String numeroEditalProEx, String protocoloART, String bioma, MetodologiaDeTrabalho metodoDeTrabalho) {
        this.codigoIdProjeto = codigoIdProjeto;
        this.nomeDoProjeto = nomeDoProjeto;
        this.coordenador = coordenador;
        this.numeroEditalProEx = numeroEditalProEx;
        this.protocoloART = protocoloART;
        this.bioma = bioma;
        this.metodoDeTrabalho = metodoDeTrabalho;
    }

    public String getCodigoIdProjeto() {
        return codigoIdProjeto;
    }

    public void setCodigoIdProjeto(String codigoIdProjeto) {
        this.codigoIdProjeto = codigoIdProjeto;
    }

    public String getNomeDoProjeto() {
        return nomeDoProjeto;
    }

    public void setNomeDoProjeto(String nomeDoProjeto) {
        this.nomeDoProjeto = nomeDoProjeto;
    }

    public String getCoordenador() {
        return coordenador;
    }

    public void setCoordenador(String coordenador) {
        this.coordenador = coordenador;
    }

    public String getNumeroEditalProEx() {
        return numeroEditalProEx;
    }

    public void setNumeroEditalProEx(String numeroEditalProEx) {
        this.numeroEditalProEx = numeroEditalProEx;
    }

    public String getProtocoloART() {
        return protocoloART;
    }

    public void setProtocoloART(String protocoloART) {
        this.protocoloART = protocoloART;
    }

    public String getBioma() {
        return bioma;
    }

    public void setBioma(String bioma) {
        this.bioma = bioma;
    }

    public MetodologiaDeTrabalho getMetodoDeTrabalho() {
        return metodoDeTrabalho;
    }

    public void setMetodoDeTrabalho(MetodologiaDeTrabalho metodoDeTrabalho) {
        this.metodoDeTrabalho = metodoDeTrabalho;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Projeto projeto = (Projeto) o;
        return Objects.equals(codigoIdProjeto, projeto.codigoIdProjeto) && Objects.equals(nomeDoProjeto, projeto.nomeDoProjeto) && Objects.equals(coordenador, projeto.coordenador) && Objects.equals(numeroEditalProEx, projeto.numeroEditalProEx) && Objects.equals(protocoloART, projeto.protocoloART) && Objects.equals(bioma, projeto.bioma) && Objects.equals(metodoDeTrabalho, projeto.metodoDeTrabalho);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoIdProjeto, nomeDoProjeto, coordenador, numeroEditalProEx, protocoloART, bioma, metodoDeTrabalho);
    }

    @Override
    public String toString() {
        return "Projeto" +
                " codigoIdProjeto: " + codigoIdProjeto +
                "\nnomeDoProjeto: " + nomeDoProjeto +
                "\nCoordenador: " + coordenador +
                "\nnumero Edital ProEx: '" + numeroEditalProEx +
                "\nProtocolo ART: " + protocoloART +
                "\nBioma: " + bioma +
                "\nEspecificicações Técnicas: " + metodoDeTrabalho;
    }
}
