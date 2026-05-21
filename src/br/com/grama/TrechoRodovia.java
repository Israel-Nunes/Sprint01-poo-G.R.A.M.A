package br.com.grama;

public class TrechoRodovia {

    private double quilometroInicial;
    private double quilometroFinal;
    private double nivelVegetacao;

    public TrechoRodovia(double quilometroInicial,
                         double quilometroFinal,
                         double nivelVegetacao) {

        this.quilometroInicial = quilometroInicial;
        this.quilometroFinal = quilometroFinal;

        setNivelVegetacao(nivelVegetacao);
    }

    public void registrarCrescimento(double taxa) {

        if (taxa < 0) {
            throw new IllegalArgumentException(
                    "A taxa de crescimento não pode ser negativa."
            );
        }

        this.nivelVegetacao += taxa;
    }

    public double getQuilometroInicial() {
        return quilometroInicial;
    }

    public double getQuilometroFinal() {
        return quilometroFinal;
    }

    public double getNivelVegetacao() {
        return nivelVegetacao;
    }

    public void setNivelVegetacao(double nivelVegetacao) {

        if (nivelVegetacao < 0) {
            throw new IllegalArgumentException(
                    "O nível da vegetação não pode ser negativo."
            );
        }

        this.nivelVegetacao = nivelVegetacao;
    }
}