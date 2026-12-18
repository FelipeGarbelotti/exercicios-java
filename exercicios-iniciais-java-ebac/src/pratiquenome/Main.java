package pratiquenome;
import java.util.Scanner;


public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Digite um numero: ");
        int numero =  sc.nextInt();

        // Crescente
        for(int i =0; i<=numero; i++){
            System.out.printf(i + " ");
        }
        System.out.println();

        //Decrescente
        for(int i = numero; i >= 0; i--){
            System.out.printf(i + " ");
        }
        System.out.println();

        if(nome.length()>6){
            for(int i = 1; i<=numero; i++){
                System.out.println(nome);
            }
        }
        else{
            System.out.println(nome);
        }

    }
}

//Teste