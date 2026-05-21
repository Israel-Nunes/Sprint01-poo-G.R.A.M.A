package br.com.grama;

public class SistemaPrincipal {

    public static void main(String[] args) {

        TrechoRodovia trecho1 =
                new TrechoRodovia(10, 15, 12);

        TrechoRodovia trecho2 =
                new TrechoRodovia(40, 50, 25);

        EquipeManutencao equipe1 =
                new EquipeManutencao(
                        "Equipe Alpha",
                        "Carlos Silva"
                );

        System.out.println("=== SISTEMA SIMA ===");

        System.out.println(
                "Trecho 1 -> KM "
                + trecho1.getQuilometroInicial()
                + " ao "
                + trecho1.getQuilometroFinal()
        );

        System.out.println(
                "Vegetação: "
                + trecho1.getNivelVegetacao()
                + " cm"
        );

        trecho1.registrarCrescimento(5);

        System.out.println(
                "Novo nível de vegetação: "
                + trecho1.getNivelVegetacao()
                + " cm"
        );

        System.out.println("--------------------------");

        System.out.println(
                "Trecho 2 -> KM "
                + trecho2.getQuilometroInicial()
                + " ao "
                + trecho2.getQuilometroFinal()
        );

        System.out.println(
                "Vegetação: "
                + trecho2.getNivelVegetacao()
                + " cm"
        );

        if (trecho2.getNivelVegetacao() >= 20) {

            System.out.println("\nALERTA:");
            System.out.println(
                    "Trecho crítico identificado."
            );

            System.out.println(
                    "Equipe responsável: "
                    + equipe1.getNomeEquipe()
            );

            System.out.println(
                    "Responsável: "
                    + equipe1.getResponsavel()
            );
        }
    }
}