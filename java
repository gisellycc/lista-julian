package atividade;
import java.util.Scanner;
import java.util.Arrays; // <---- IMPORTANTE

public class PrimeiraAtividade {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um número: ");
        String a = teclado.next();

        System.out.print("Digite outro número: ");
        String b = teclado.next();

        // Verifica se têm o mesmo tamanho
        if (a.length() != b.length()) {
            System.out.println("Não é permutação");
            return; // encerra o programa aqui
        }

        // Converte as strings para vetores de caracteres
        char[] digitosA = a.toCharArray();
        char[] digitosB = b.toCharArray();

        // Ordena os vetores
        Arrays.sort(digitosA);
        Arrays.sort(digitosB);

        // Compara os dois vetores
        if (Arrays.equals(digitosA, digitosB)) {
            System.out.println("É permutação");
        } else {
            System.out.println("Não é permutação");
        }

        teclado.close();
    }
}







import java.util.Scanner;
import java.util.Arrays;


public class PrimeiroPrograma{
    public static void main(String[]args){
    Scanner teclado = new Scanner(System.in); 
    
    int[] num = new int[10];
    
    System.out.print("Digite o numero");
    for (int i = 0; i < 10; i++){
        System.out.print("numero: ");
        num[i] = teclado.nextInt();
    }
     Arrays.sort(num);
     
     System.out.println("Crescente");
     for (int i = 0; i < 10; i++){
         System.out.print(num[i]);
     }
                            
}
    }
mport java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite uma palavra: ");
        String palavra = teclado.nextLine();

        // Converte a palavra para um vetor de caracteres
        char[] vetor = palavra.toCharArray();

        boolean ehPalindromo = true;

        // Verifica se o primeiro e o último são iguais, depois o segundo e o penúltimo, etc.
        for (int i = 0; i < vetor.length / 2; i++) {
            if (vetor[i] != vetor[vetor.length - 1 - i]) {
                ehPalindromo = false;
                break;
            }
        }

        // Mostra o resultado
        if (ehPalindromo) {
            System.out.println("É um palíndromo!");
        } else {
            System.out.println("Não é um palíndromo.");
        }

        teclado.close();
    }
}
        
