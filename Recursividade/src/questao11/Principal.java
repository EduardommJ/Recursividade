package questao11;
import java.util.Scanner;
public class Principal {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Palindromo palindromo = new Palindromo();

        System.out.println("Escreva uma palavra: ");
        String palavra = sc.nextLine();

        System.out.println(palindromo.isPalindromo(palavra, 0, palavra.length() - 1 ));

        sc.close();
    }
}
