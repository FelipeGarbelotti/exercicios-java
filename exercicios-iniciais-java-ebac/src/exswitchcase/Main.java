package exswitchcase;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf("Digite um numero natural: ");
        int n = scanner.nextInt();

        switch (n) {
            case 0:
                System.out.println("Você digitou o número 0");
                break;
            case 1:
                System.out.println("Você digitou o número 1");
                break;
            case 2:
                System.out.println("Você digitou o número 2");
                break;
            case 3:
                System.out.println("Você digitou o número 3");
                break;
            case 4:
                System.out.println("Você digitou o número 4");
                break;
            case 5:
                System.out.println("Você digitou o número 5");
                break;
            default:
                System.out.println("Você digitou um número maior que 5");


        }
    scanner.close();
    }
}