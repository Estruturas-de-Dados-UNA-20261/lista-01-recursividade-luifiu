import java.util.Scanner;

public class Recursao {

    // 1. Potência recursiva: x^n
    static int potencia(int x, int n) {
        if (n == 0) return 1;
        return x * potencia(x, n - 1);
    }

    // 2. Sequência na ordem inversa sem vetor
    static void inversa(Scanner sc, int n) {
        int x = sc.nextInt();
        if (n > 1) inversa(sc, n - 1);
        System.out.print(x + " ");
    }

    // 3. Decimal para binário
    static void decimalParaBinario(int n) {
        if (n == 0) return;
        decimalParaBinario(n / 2);
        System.out.print(n % 2);
    }

    // 4. Maior elemento de um vetor
    static int maior(int[] v, int n) {
        if (n == 1) return v[0];
        int m = maior(v, n - 1);
        return v[n - 1] > m ? v[n - 1] : m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Teste 1: Potência
        System.out.println("=== Potencia ===");
        System.out.println("2^10 = " + potencia(2, 10));
        System.out.println("3^4  = " + potencia(3, 4));

        // Teste 2: Sequência inversa
        System.out.println("\n=== Sequencia Inversa ===");
        System.out.print("Digite 5 numeros: ");
        inversa(sc, 5);
        System.out.println();

        // Teste 3: Decimal para binário
        System.out.println("\n=== Decimal para Binario ===");
        System.out.print("12 em binario: ");
        decimalParaBinario(12);
        System.out.println();
        System.out.print("25 em binario: ");
        decimalParaBinario(25);
        System.out.println();

        // Teste 4: Maior elemento
        System.out.println("\n=== Maior Elemento ===");
        int[] v = {3, 7, 1, 9, 4, 2};
        System.out.println("Maior de {3,7,1,9,4,2} = " + maior(v, v.length));

        sc.close();
    }
}