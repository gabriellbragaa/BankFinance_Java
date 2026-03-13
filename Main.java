// Origin: Gabriel Braga Martins
// Date: 4 de março de 2026 

package fintrank;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FinTrackService service = new FinTrackService();

        int opcao;

        do {
            System.out.println("\n=== FINTRACK - CONTROLE FINANCEIRO ===");
            System.out.println("1 - Adicionar Receita");
            System.out.println("2 - Adicionar Despesa");
            System.out.println("3 - Listar Transações");
            System.out.println("4 - Ver Saldo");
            System.out.println("5 - Remover Transação");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {

                    case 1:
                        System.out.print("Descrição: ");
                        String descR = sc.nextLine();

                        System.out.print("Valor: ");
                        double valorR = Double.parseDouble(sc.nextLine());

                        service.adicionarTransacao(descR, valorR, "receita");
                        System.out.println("Receita adicionada.");
                        break;

                    case 2:
                        System.out.print("Descrição: ");
                        String descD = sc.nextLine();

                        System.out.print("Valor: ");
                        double valorD = Double.parseDouble(sc.nextLine());

                        service.adicionarTransacao(descD, valorD, "despesa");
                        System.out.println("Despesa adicionada.");
                        break;

                    case 3:
                        service.listarTransacoes();
                        break;

                    case 4:
                        System.out.println("Saldo atual: " + service.calcularSaldo());
                        break;

                    case 5:
                        service.listarTransacoes();
                        System.out.print("Digite o índice para remover: ");
                        int indice = Integer.parseInt(sc.nextLine());
                        service.removerTransacao(indice);
                        break;

                    case 6:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido.");
                opcao = 0;
            }

        } while (opcao != 6);

        sc.close();
    }
}
