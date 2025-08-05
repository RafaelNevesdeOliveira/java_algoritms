package br.com.rafael.desafios.ordenacao.selecao;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class ComparacaoArrayArrayList {
    public static void main(Scanner sc){
        int size = 100_000;

        // ---------- ARRAY   Estrutura fixa e rápida com acesso direto por índice, mas sem flexibilidade.----------
        String[] pokemonsArray = new String[size];

//        INSERT
        long initInsertArray = System.nanoTime();
        for(int i = 0; i < size; i++){
            pokemonsArray[i] = "Pokemon" + i;
        }
        long endInsertArray = System.nanoTime();

//        READ
        long initReadArray = System.nanoTime();
        for(int i = 0;i < size; i++){
            String p = pokemonsArray[i];
        }
        long endReadArray = System.nanoTime();

        // ---------- ArrayList Lista dinâmica baseada em array, com acesso rápido e crescimento automático.----------
        List<String> pokemonsList = new ArrayList<>();

//        INSERT
        long initInsertList = System.nanoTime();
        for(int i = 0; i <  size; i++){
            pokemonsList.add("Pokemon" + i);
        }
        long endInsertList = System.nanoTime();

        long initReadList = System.nanoTime();
        for(int i = 0; i < size; i++){
            String p = pokemonsList.get(i);
        }
        long endReadList = System.nanoTime();

        // ---------- LinkedList Lista encadeada eficiente para inserções/remoções, mas lenta para acesso por índice.----------
        LinkedList<String> pokemonLinkedList = new LinkedList<>();

//        INSERT
        long initInsertLinkedList = System.nanoTime();
        for(int i = 0; i < size; i++){
            pokemonLinkedList.add("Pokenon" + i);
        }
        long endInsertLinkedList = System.nanoTime();

//        READ
        long initReadLinkedList = System.nanoTime();
        for(int i = 0; i < size; i++){
            String p = pokemonLinkedList.get(i);
        }
        long endReadLinkedList = System.nanoTime();

        System.out.printf("ARRAY:\n");
        System.out.printf("  Inserção: %.3f ms\n", (initInsertArray - endInsertArray) / 1_000_000.0);
        System.out.printf("  Leitura:  %.3f ms\n\n", (initReadArray - endReadArray) / 1_000_000.0);

        System.out.printf("ARRAYLIST:\n");
        System.out.printf("  Inserção: %.3f ms\n", (initInsertList - endInsertList) / 1_000_000.0);
        System.out.printf("  Leitura:  %.3f ms\n", (initReadList - endReadList) / 1_000_000.0);

        System.out.println("LINKEDLIST:\n");
        System.out.printf("  Inserção: %.3f ms\n", (initInsertLinkedList - endInsertLinkedList) / 1_000_000.0);
        System.out.printf("  Leitura:  %.3f ms\n", (initReadLinkedList - endReadLinkedList) / 1_000_000.0);
    }
}
