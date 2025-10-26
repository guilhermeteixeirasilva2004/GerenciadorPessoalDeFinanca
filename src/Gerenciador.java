import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Gerenciador{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Transacao> transacoes = new ArrayList<>();

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n--- MENU DE TRANSAÇÕES ---");
            System.out.println("1 - Adicionar transação");
            System.out.println("2 - Remover transação");
            System.out.println("3 - Editar transação");
            System.out.println("4 - Ver transações");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.println("Você escolheu: Adicionar transação.");
                        System.out.print("Digite a descrição: ");
                        String descricao = scanner.nextLine();

                        System.out.print("Digite o valor (ex: 50,25): ");
                        double valor = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.print("Digite o tipo (1 para Entrada, 2 para Saída): ");
                        int tipoOpcao = scanner.nextInt();
                        scanner.nextLine();

                        String tipo = (tipoOpcao == 1) ? "Entrada" : "Saída";

                        Transacao novaTransacao = new Transacao(descricao, valor, tipo);
                        transacoes.add(novaTransacao);

                        System.out.println("Transação adicionada com sucesso!");
                        break;

                    case 2:
                        System.out.println("Você escolheu: Remover transação.");
                        if (transacoes.isEmpty()) {
                            System.out.println("Nenhuma transação para remover.");
                        } else {
                            System.out.println("Qual transação deseja remover? (digite o número)");
                            listarTransacoes(transacoes); // Mostra a lista

                            System.out.print("Número: ");
                            int indexParaRemover = scanner.nextInt() - 1;
                            scanner.nextLine();

                            if (indexParaRemover >= 0 && indexParaRemover < transacoes.size()) {
                                transacoes.remove(indexParaRemover);
                                System.out.println("Transação removida com sucesso!");
                            } else {
                                System.out.println("Número inválido.");
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Você escolheu: Editar transação.");
                        if (transacoes.isEmpty()) {
                            System.out.println("Nenhuma transação para editar.");
                        } else {
                            System.out.println("Qual transação deseja editar? (digite o número)");
                            listarTransacoes(transacoes);

                            System.out.print("Número: ");
                            int indexParaEditar = scanner.nextInt() - 1;
                            scanner.nextLine();

                            if (indexParaEditar >= 0 && indexParaEditar < transacoes.size()) {
                                Transacao t = transacoes.get(indexParaEditar);

                                System.out.println("Editando: " + t);
                                System.out.print("Nova descrição (deixe em branco para não alterar): ");
                                String novaDescricao = scanner.nextLine();
                                if (!novaDescricao.isEmpty()) {
                                    t.setDescricao(novaDescricao);
                                }

                                System.out.print("Novo valor (digite 0 para não alterar): ");
                                double novoValor = scanner.nextDouble();
                                scanner.nextLine();
                                if (novoValor != 0) {
                                    t.setValor(novoValor);
                                }
                                System.out.println("Transação atualizada!");

                            } else {
                                System.out.println("Número inválido.");
                            }
                        }
                        break;

                    case 4:
                        System.out.println("Você escolheu: Ver transações.");
                        listarTransacoes(transacoes);
                        break;

                    case 5:
                        System.out.println("Saindo do programa...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite o formato esperado (números para valores e opções).");
                scanner.next();
                opcao = 0;
            }
        }

        scanner.close();
    }

    public static void listarTransacoes(ArrayList<Transacao> lista) {
        if (lista.isEmpty()) {
            System.out.println("A lista de transações está vazia.");
        } else {
            System.out.println("\n--- SUAS TRANSAÇÕES ---");
            double total = 0;
            for (int i = 0; i < lista.size(); i++) {
                Transacao t = lista.get(i);
                System.out.println((i + 1) + ". " + t);

                if(t.getTipo().equals("Entrada")) {
                    total += t.getValor();
                } else {
                    total -= t.getValor();
                }
            }
            System.out.println("-------------------------");
            System.out.println("SALDO TOTAL: R$" + String.format("%.2f", total));
        }
    }
}