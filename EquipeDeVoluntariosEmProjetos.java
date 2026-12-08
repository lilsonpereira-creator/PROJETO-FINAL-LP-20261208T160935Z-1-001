package MeuSistemaReflorestamento;

import java.util.Objects;

public class EquipeDeVoluntariosEmProjetos {
    private String nome;
    private String cpf;
    private String matricula;
    private boolean termoVoluntariadoAssinado;

    public EquipeDeVoluntariosEmProjetos(String nome, String cpf, String matricula, boolean termoVoluntariadoAssinado) {
        this.nome = nome;
        this.cpf = cpf;
        this.matricula = matricula;
        this.termoVoluntariadoAssinado = termoVoluntariadoAssinado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public boolean isTermoVoluntariadoAssinado() {
        return termoVoluntariadoAssinado;
    }

    public void setTermoVoluntariadoAssinado(boolean termoVoluntariadoAssinado) {
        this.termoVoluntariadoAssinado = termoVoluntariadoAssinado;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EquipeDeVoluntariosEmProjetos that = (EquipeDeVoluntariosEmProjetos) o;
        return termoVoluntariadoAssinado == that.termoVoluntariadoAssinado && Objects.equals(nome, that.nome) && Objects.equals(cpf, that.cpf) && Objects.equals(matricula, that.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, cpf, matricula, termoVoluntariadoAssinado);
    }

    @Override
    public String toString() {
        return "Voluntario{" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", matricula='" + matricula + '\'' +
                ", termoVoluntariadoAssinado=" + termoVoluntariadoAssinado +
                '}';
    }
}
