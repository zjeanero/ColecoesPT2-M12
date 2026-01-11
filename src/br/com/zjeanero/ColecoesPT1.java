package br.com.zjeanero;

import java.util.Arrays;

public class ColecoesPT1 {

    public static void main(String[] args) {

        String alunos = "Tiago,Lucas,Melissa,Júlia";
        String[] pessoas = alunos.split(",");

        Arrays.sort(pessoas);
        System.out.println("***** NOMES ORDENADOS *****");

        for(String pessoa : pessoas) {
            System.out.println(pessoa);
        }

    }
}


