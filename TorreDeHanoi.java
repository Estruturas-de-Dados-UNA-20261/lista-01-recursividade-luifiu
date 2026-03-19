public class TorreDeHanoi {

    /**
     * Resolve a Torre de Hanói de forma recursiva.
     *
     * @param n        Número de discos a serem movidos
     * @param origem   Pino de origem (ex: 'A')
     * @param destino  Pino de destino (ex: 'C')
     * @param auxiliar Pino auxiliar (ex: 'B')
     */
    public static void resolverTorreHanoi(int n, char origem, char destino, char auxiliar) {
        // Caso base: se há apenas 1 disco, mova diretamente da origem para o destino
        if (n == 1) {
            System.out.println("Mover disco 1 do pino " + origem + " para o pino " + destino);
            return;
        }

        // Passo 1: Mover os n-1 discos superiores da origem para o auxiliar,
        //          usando o destino como pino auxiliar
        resolverTorreHanoi(n - 1, origem, auxiliar, destino);

        // Passo 2: Mover o disco maior (disco n) da origem para o destino
        System.out.println("Mover disco " + n + " do pino " + origem + " para o pino " + destino);

        // Passo 3: Mover os n-1 discos do auxiliar para o destino,
        //          usando a origem como pino auxiliar
        resolverTorreHanoi(n - 1, auxiliar, destino, origem);
    }

    public static void main(String[] args) {
        int numeroDeDisco = 3; // Número de discos

        System.out.println("=== Torre de Hanói com " + numeroDeDisco + " disco(s) ===\n");
        System.out.println("Pino Origem:   A");
        System.out.println("Pino Auxiliar: B");
        System.out.println("Pino Destino:  C");
        System.out.println();
        System.out.println("--- Etapas ---");

        resolverTorreHanoi(numeroDeDisco, 'A', 'C', 'B');

        // Total de movimentos = 2^n - 1
        int totalMovimentos = (int) Math.pow(2, numeroDeDisco) - 1;
        System.out.println("\nTotal de movimentos: " + totalMovimentos);
    }
}
