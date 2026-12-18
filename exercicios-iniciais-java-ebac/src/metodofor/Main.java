package metodofor;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.printf("Se você deseja ver o for crescente digite 1,\nse deseja ver o for decrescente digite 2: ");
        int n = scan.nextInt();

        if(n==1){
            forCrescente();
        }
        else if(n==2){
            forDecrescente();
        }
        else{
            System.out.println("Digite apenas 1 ou 2!");
        }
    }

    public static void forCrescente(){
        for(int i = 0; i <= 100; i++){
            System.out.println(i);
        }
    }

    public static void forDecrescente(){
        for(int i=100; i>=0; i--){
            System.out.println(i);
        }
    }
}
