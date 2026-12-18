package dowhile;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int resposta = 2;

        do{
            System.out.println("Você quer sair do loop?\n1 pra sim, 2 pra não ");
            resposta = sc.nextInt();
        } while (resposta == 2);
        sc.close();
    }
}
