package br.com.zjeanero;

import java.util.Map;
import java.util.TreeMap;

public class ColecoesPT2 {

    public static void main(String[] args) {
        AlunosOrdenadosMF();
    }

    private static void AlunosOrdenadosMF() {

        System.out.println("***** ALUNOS ORDENADOS *****");
        Map<Integer, String> alunos = new TreeMap<>();
        alunos.put(4, " Tiago");
        alunos.put(2, " Lucas");
        alunos.put(3, " Melissa");
        alunos.put(1, " Júlia");

        alunos.forEach((key, value) -> System.out.println(key + " " + value));

        System.out.println("***** ALUNOS ORDENADOS E GENEROS *****");


        System.out.println("---MASCULINOS---");
        String nomesM1 = alunos.get(2);
        String nomesM2 = alunos.get(4);
        System.out.println(nomesM1 + "," + nomesM2);

        System.out.println("---FEMININOS---");
        String nomesF1 = alunos.get(1);
        String nomesF2 = alunos.get(3);
        System.out.println(nomesF1 + "," + nomesF2);

    }
}
