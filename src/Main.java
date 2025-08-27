import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite um número positivo: ");
        int n = sc.nextInt();


        System.out.println("\nCrescente de 0 até " + n + ":");
        for (int i = 0; i <= n; i++) {
            System.out.print(i + " ");
        }


        System.out.println("\n\nDecrescente de " + n + " até 0:");
        int j = n;
        while (j >= 0) { // usando while para variar a estrutura de repetição
            System.out.print(j + " ");
            j--;
        }


        System.out.println("\n");
        if (nome.length() > 6) {

            for (int k = 0; k < 6; k++) {
                System.out.println(nome);
            }
        } else {

            System.out.println(nome);
        }

        sc.close();
    }
}