package br.com.rafael.desafios.quicksort;

import java.util.Scanner;

public class FatorialExample {
    public static void main(Scanner sc){
        int number = 5;

        System.out.println("Número: " + number);

        int resultRecursive = fatorialRecursive(number);
        System.out.println("Fatorial (recursivo): " + resultRecursive);

        int resultWhile = fatorialWithWhile(number);
        System.out.println("Fatorial (while): " + resultWhile);

        int resultFor = fatorialWithFor(number);
        System.out.println("Fatorial (for): " + resultFor);
    }

//    Fatorial with recursive
    public static int fatorialRecursive(int n){
        if(n == 1) return 1;
        return n * fatorialRecursive(n - 1);
    }

//    Fatorial with while
    public static int fatorialWithWhile(int n){
        int result = 1;
        while( n > 1){
            result *= n;
            n--;
        }
        return result;
    }

//    Fatorial with for
    public static int fatorialWithFor(int n){
        int result = 1;
        for(int i = n; i > 1; i--){
            result *= i;
        }
        return result;
    }
}
