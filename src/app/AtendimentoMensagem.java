package app;

import java.util.Scanner;

import entities.Mensagem;
import fila.FilaMensagens;

/*
 * Integrantes do grupo:
 * Nome: Felipe Del Col - RM: 556176
 */

public class AtendimentoMensagem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FilaMensagens filaMensagem = new FilaMensagens(10);
        FilaMensagens filaResolucao = new FilaMensagens(10);
        FilaMensagens filaResposta = new FilaMensagens(10);

        int opcao;

        do {
            System.out.println("\n====== MENU ======");
            System.out.println("0 - Encerrar");
            System.out.println("1 - Receber mensagem");
            System.out.println("2 - Atender mensagem");
            System.out.println("3 - Processar resolução");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Contato: ");
                    String contato = sc.nextLine();

                    System.out.print("Motivo (1-reclamação / 2-sugestão): ");
                    int motivo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Mensagem: ");
                    String texto = sc.nextLine();

                    Mensagem nova = new Mensagem(nome, contato, motivo, texto);
                    filaMensagem.enqueue(nova);

                    System.out.println("Mensagem recebida!");
                    break;

                case 2:
                    Mensagem msg = filaMensagem.dequeue();

                    if (msg != null) {
                        System.out.println(msg);

                        System.out.println("\n1 - Resolver");
                        System.out.println("2 - Encaminhar");
                        int escolha = sc.nextInt();

                        if (escolha == 1) {
                            System.out.println("Resposta enviada: problema resolvido!");
                        } else {
                            filaResolucao.enqueue(msg);
                            System.out.println("Encaminhado para resolução.");
                        }
                    }
                    break;

                case 3:
                    Mensagem pendente = filaResolucao.dequeue();

                    if (pendente != null) {
                        filaResposta.enqueue(pendente);
                        System.out.println("Resposta enviada ao cliente.");
                    }
                    break;

                case 0:
                    if (!filaMensagem.isEmpty()) {
                        System.out.println("Ainda existem mensagens pendentes!");
                        opcao = -1;
                    }
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
        System.out.println("Sistema encerrado.");
    }
}
