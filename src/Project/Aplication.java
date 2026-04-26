package Project;

import java.util.Locale;
import java.util.Scanner;

public class Aplication {

    static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);
        ContaBancaria conta;

        System.out.println("Digite seu nome: ");
        String nome = input.nextLine();

        System.out.println("Digite o numero da sua conta: ");
        int numeroConta = input.nextInt();



        System.out.println("Quer transferir algum valor para a conta (S ou N)");
        char opcaoTransferencia = input.next().charAt(0);

        if (opcaoTransferencia == 'S' || opcaoTransferencia == 's') {

            System.out.println("Digite seu valor: ");
            double depositoInicial = input.nextDouble();
            System.out.println("Conta criada com sucesso");
            conta = new ContaBancaria(nome, numeroConta, depositoInicial);
            System.out.println(conta);

        }else if (opcaoTransferencia == 'N' || opcaoTransferencia == 'n') {

            System.out.println("Conta criada com sucesso");
            conta = new ContaBancaria(nome, numeroConta);
            System.out.println(conta);

        }

        System.out.println(
                "1 - Depositar\n" +
                "2 - Sacar\n" +
                "3 - Ver saldo\n" +
                "4 - Alterar nome da conta\n" +
                "0 - Sair");

        int opcao = input.nextInt();

        conta =  new ContaBancaria(nome, numeroConta);
        while (opcao != 0) {



            switch (opcao) {
                case 1:
                    System.out.println("Digite o valor do deposito: ");
                    double deposito = input.nextDouble();

                    if (deposito <= 0 ) {
                        System.out.println("valor invalido");
                    }else {
                        conta.depositar(deposito);
                        System.out.println("seu saldo é de: " + conta.getSaldo());
                    }
                    break;
                case 2:
                    System.out.println("Digite o valor do saque: ");
                    double saque = input.nextDouble();

                    if (saque > conta.getSaldo()) {
                        System.out.println("não é possivel sacar um valor maior que o que tem na conta");
                    }else {
                        conta.sacar(saque);
                        System.out.println("seu saldo é de: " +conta.getSaldo());
                    }
                        break;

                    case 3:
                        System.out.println(conta);
                        break;
                            case 4:
                                System.out.println("Digite o novo nome: ");
                                input.nextLine();
                                conta.setNome(input.nextLine());
                                break;
            }
            System.out.println("1 - Depositar\n" +
                    "2 - Sacar\n" +
                    "3 - Ver saldo\n" +
                    "4 - Alterar nome da conta\n" +
                    "0 - Sair");
            opcao = input.nextInt();
        }



    }
    }
