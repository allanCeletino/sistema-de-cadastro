

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Banco banco = new Banco();
        Scanner sc = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("\n=== SISTEMA BANCÁRIO ===");
            System.out.println("1 - Criar Conta Corrente");
            System.out.println("2 - Criar Conta Poupança");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Listar Contas");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    System.out.println("Nome:");
                    sc.nextLine();
                    String nome = sc.nextLine();

                    System.out.println("CPF:");
                    String cpf = sc.nextLine();

                    System.out.println("Número da conta:");
                    int numero = sc.nextInt();

                    Cliente cliente = new Cliente(nome, cpf);
                    ContaCorrente cc = new ContaCorrente(numero, cliente);

                    banco.adicionarConta(cc);

                    System.out.println("Conta Corrente criada!");
                    break;

                case 2:

                    System.out.println("Nome:");
                    sc.nextLine();
                    String nome2 = sc.nextLine();

                    System.out.println("CPF:");
                    String cpf2 = sc.nextLine();

                    System.out.println("Número da conta:");
                    int numero2 = sc.nextInt();

                    Cliente cliente2 = new Cliente(nome2, cpf2);
                    ContaPoupanca cp = new ContaPoupanca(numero2, cliente2);

                    banco.adicionarConta(cp);

                    System.out.println("Conta Poupança criada!");
                    break;

                case 3:

                    System.out.println("Número da conta:");
                    int contaDep = sc.nextInt();

                    Conta contaD = banco.buscarConta(contaDep);

                    if (contaD != null) {
                        System.out.println("Valor:");
                        double valor = sc.nextDouble();
                        contaD.depositar(valor);
                    } else {
                        System.out.println("Conta não encontrada");
                    }

                    break;

                case 4:

                    System.out.println("Número da conta:");
                    int contaSaq = sc.nextInt();

                    Conta contaS = banco.buscarConta(contaSaq);

                    if (contaS != null) {
                        System.out.println("Valor:");
                        double valor = sc.nextDouble();
                        contaS.sacar(valor);
                    } else {
                        System.out.println("Conta não encontrada");
                    }

                    break;

                case 5:
                    banco.listarContas();
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        } while (opcao != 0);

        sc.close();
    }
}