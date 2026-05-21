package br.com.grama;

public class TrechoRodoviaTest {

    public static void main(String[] args) {

        System.out.println("=== TESTES DO SISTEMA ===");

        TrechoRodovia trecho =
                new TrechoRodovia(10, 15, 10);

        trecho.registrarCrescimento(5);

        if (trecho.getNivelVegetacao() == 15) {

            System.out.println(
                    "Teste de crescimento: OK"
            );

        } else {

            System.out.println(
                    "Teste de crescimento: FALHOU"
            );
        }

        try {

            trecho.setNivelVegetacao(-5);

            System.out.println(
                    "Teste de validação: FALHOU"
            );

        } catch (IllegalArgumentException erro) {

            System.out.println(
                    "Teste de validação: OK"
            );
        }
    }
}