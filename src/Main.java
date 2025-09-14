import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o nome de usuário: ");
        String nome_usuario =  sc.next();

        System.out.print("Digite um número positivo: ");
        int numero =  sc.nextInt();

        System.out.println("Ordem Crescente");
        for (int i = 0; i <= numero; i++) {
            System.out.println(i);
        }

        System.out.println("Ordem Decrescente");
        while(numero >= 0) {
            System.out.println(numero);
            numero--;
        }


        if (nome_usuario.length() > 6) {
            int contador = 0;
            while(contador < nome_usuario.length()) {
                System.out.println(nome_usuario);
                contador++;
            }
        }
        else {
            System.out.println(nome_usuario);
        }

    }
}