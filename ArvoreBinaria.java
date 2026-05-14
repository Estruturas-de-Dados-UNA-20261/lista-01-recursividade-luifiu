import java.util.Scanner;

// Classe No - representa cada nó da árvore
class No {
    int x;
    No esq;
    No dir;

    public No(int x) {
        this.x = x;
        this.esq = null;
        this.dir = null;
    }
}

// Classe Arvore - gerencia a árvore binária de busca
class Arvore {
    No raiz;

    public Arvore() {
        this.raiz = null;
    }

    // Inserir um valor na árvore
    public void inserir(int x) {
        No novo = new No(x);

        if (raiz == null) {
            raiz = novo;
            System.out.println("  [✓] Raiz criada com valor " + x);
            return;
        }

        No atual = raiz;
        No pai = null;

        while (atual != null) {
            pai = atual;
            if (x < atual.x) {
                System.out.println("  " + x + " < " + atual.x + " → vai para esquerda");
                atual = atual.esq;
            } else if (x > atual.x) {
                System.out.println("  " + x + " > " + atual.x + " → vai para direita");
                atual = atual.dir;
            } else {
                System.out.println("  [!] Valor " + x + " já existe na árvore.");
                return;
            }
        }

        if (x < pai.x) {
            pai.esq = novo;
        } else {
            pai.dir = novo;
        }

        System.out.println("  [✓] Valor " + x + " inserido com sucesso!");
    }

    // Buscar um valor na árvore
    public No buscar(int x) {
        No atual = raiz;
        System.out.println("\n  Buscando " + x + "...");

        while (atual != null) {
            System.out.print("  Visitando nó " + atual.x);
            if (x == atual.x) {
                System.out.println(" → ENCONTRADO!");
                return atual;
            } else if (x < atual.x) {
                System.out.println(" → vai para esquerda");
                atual = atual.esq;
            } else {
                System.out.println(" → vai para direita");
                atual = atual.dir;
            }
        }

        System.out.println("  [✗] Valor " + x + " não encontrado.");
        return null;
    }

    // Percurso In-Ordem (esquerda → raiz → direita) → resultado em ordem crescente
    public void inOrdem(No no) {
        if (no != null) {
            inOrdem(no.esq);
            System.out.print(no.x + " ");
            inOrdem(no.dir);
        }
    }

    // Percurso Pré-Ordem (raiz → esquerda → direita)
    public void preOrdem(No no) {
        if (no != null) {
            System.out.print(no.x + " ");
            preOrdem(no.esq);
            preOrdem(no.dir);
        }
    }

    // Percurso Pós-Ordem (esquerda → direita → raiz)
    public void posOrdem(No no) {
        if (no != null) {
            posOrdem(no.esq);
            posOrdem(no.dir);
            System.out.print(no.x + " ");
        }
    }

    // Exibir a árvore de forma visual no terminal
    public void exibir() {
        if (raiz == null) {
            System.out.println("  Árvore vazia.");
            return;
        }
        System.out.println();
        exibirRecursivo(raiz, "", true);
    }

    private void exibirRecursivo(No no, String prefixo, boolean ehDireita) {
        if (no.dir != null) {
            exibirRecursivo(no.dir, prefixo + (ehDireita ? "│   " : "    "), true);
        }
        System.out.println(prefixo + (ehDireita ? "└── " : "┌── ") + no.x);
        if (no.esq != null) {
            exibirRecursivo(no.esq, prefixo + (ehDireita ? "    " : "│   "), false);
        }
    }
}

// Classe principal com menu interativo
public class ArvoreBinaria {

    public static void main(String[] args) {
        Arvore arvore = new Arvore();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   ÁRVORE BINÁRIA DE BUSCA            ║");
        System.out.println("║   Estrutura de Dados — Aula Prática  ║");
        System.out.println("╚══════════════════════════════════════╝");

        while (opcao != 0) {
            System.out.println("\n┌─── MENU ───────────────────────┐");
            System.out.println("│  1. Inserir valor               │");
            System.out.println("│  2. Buscar valor                │");
            System.out.println("│  3. Exibir árvore               │");
            System.out.println("│  4. In-Ordem  (crescente)       │");
            System.out.println("│  5. Pré-Ordem                   │");
            System.out.println("│  6. Pós-Ordem                   │");
            System.out.println("│  7. Carregar exemplo da aula    │");
            System.out.println("│  0. Sair                        │");
            System.out.println("└────────────────────────────────┘");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Entrada inválida.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Valor a inserir: ");
                    try {
                        int v = Integer.parseInt(scanner.nextLine().trim());
                        System.out.println();
                        arvore.inserir(v);
                    } catch (NumberFormatException e) {
                        System.out.println("[!] Número inválido.");
                    }
                    break;

                case 2:
                    System.out.print("Valor a buscar: ");
                    try {
                        int v = Integer.parseInt(scanner.nextLine().trim());
                        No resultado = arvore.buscar(v);
                        if (resultado != null) {
                            System.out.println("  Nó encontrado: x = " + resultado.x);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("[!] Número inválido.");
                    }
                    break;

                case 3:
                    System.out.println("\n  Estrutura da árvore:");
                    arvore.exibir();
                    break;

                case 4:
                    System.out.print("\n  In-Ordem:  ");
                    arvore.inOrdem(arvore.raiz);
                    System.out.println();
                    break;

                case 5:
                    System.out.print("\n  Pré-Ordem: ");
                    arvore.preOrdem(arvore.raiz);
                    System.out.println();
                    break;

                case 6:
                    System.out.print("\n  Pós-Ordem: ");
                    arvore.posOrdem(arvore.raiz);
                    System.out.println();
                    break;

                case 7:
                    arvore = new Arvore();
                    int[] exemplo = {16, 8, 23, 4, 19, 27, 5};
                    System.out.println("\n  Inserindo exemplo da aula: 16, 8, 23, 4, 19, 27, 5\n");
                    for (int v : exemplo) {
                        System.out.println("→ Inserindo " + v + ":");
                        arvore.inserir(v);
                    }
                    System.out.println("\n  Árvore carregada!");
                    arvore.exibir();
                    break;

                case 0:
                    System.out.println("\nAté mais! 👋");
                    break;

                default:
                    System.out.println("[!] Opção inválida.");
            }
        }

        scanner.close();
    }
}
