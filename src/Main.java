import br.com.rafael.desafios.Calculadora;
import br.com.rafael.desafios.ordenacao.selecao.ComparacaoArrayArrayList;
import br.com.rafael.desafios.quicksort.FatorialExample;

import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Meus Desafios ===");
        System.out.println("1 - Calculadora");
        System.out.println("2 - Array | ArrayList | Linked List - Tempo de execução");
        System.out.println("3 - Função recursiva");
        System.out.print("Escolha uma opção: ");
        int opcao = sc.nextInt();

        switch (opcao){
            case 1 -> Calculadora.executar(sc);
            case 2 -> ComparacaoArrayArrayList.main(sc);
            case 3 -> FatorialExample.main(sc);
            default -> System.out.println("Opção inválida");
        }

        sc.close();
    }
}