package maiornumero;

import java.util.Scanner;

public class Main {
    public static void main(String[] arg){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        int n1 = scanner.nextInt();

        System.out.println("Digite o segundo numero: ");
        int n2 = scanner.nextInt();

        //usando if e else
        if(n1>n2){
            System.out.println("O maior número é: " + n1);
        } else if (n1<n2) {
            System.out.println("O maior número é: " + n2);
        }
        else{
            System.out.println("N1 é igual a N2");
        }

    }
}
