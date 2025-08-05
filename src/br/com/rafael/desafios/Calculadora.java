package br.com.rafael.desafios;

import java.util.Scanner;

public class Calculadora {

    public static void executar(Scanner sc){
        System.out.print("Digite o primeiro número: ");
        double a = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double b = sc.nextDouble();

        System.out.print("Digite a operação (+ - * / ): ");
        char op = sc.next().charAt(0);

        double resultado = switch (op){
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> b != 0 ? a / b : Double.NaN;
            default -> {
                System.out.println("Operação inválida");
                yield Double.NaN;
            }
        };

        System.out.println("Resultado: "+ resultado);
    }
}
