package br.com.grama;

public class EquipeManutencao {

    private String nomeEquipe;
    private String responsavel;

    public EquipeManutencao(String nomeEquipe,
                            String responsavel) {

        this.nomeEquipe = nomeEquipe;
        this.responsavel = responsavel;
    }

    public String getNomeEquipe() {
        return nomeEquipe;
    }

    public String getResponsavel() {
        return responsavel;
    }
}