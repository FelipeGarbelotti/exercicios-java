package exwhile;

import java.util.Scanner;

public class Main {
    public static void  main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número:");

        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Por favor, digite um número:");
            scanner.next(); // Limpa a entrada inválida
        }
        int numero = scanner.nextInt();
    }
}
