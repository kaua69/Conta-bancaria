package Project;

import java.util.Scanner;

public class Aplication {

    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria();

        System.out.println("Digite seu nome: ");
        conta.titular = input.nextLine();

        System.out.println("Digite sua conta: ");
        conta.numeroConta = input.nextInt();

        System.out.println("Digite quanto você transferiu para essa banco");
        conta.saldo = input.nextInt();

        conta.exibirSaldo();

        System.out.println("1 - Depositar\n" +
                "2 - Sacar\n" +
                "3 - Ver saldo\n" +
                "0 - Sair");

        int opcao = input.nextInt();

        while (opcao != 0) {

            switch (opcao) {
                case 1:
                    System.out.println("Digite o valor do deposito: ");
                    double deposito = input.nextDouble();

                    if (deposito <= 0 ) {
                        System.out.println("valor invalido");
                    }else {
                        conta.depositar(deposito);
                        System.out.println("seu saldo é de: " + conta.exibirSaldo());
                    }
                    break;
                case 2:
                    System.out.println("Digite o valor do saque: ");
                    double saque = input.nextDouble();

                    if (saque >= conta.saldo) {
                        System.out.println("não é possivel sacar um valor maior que o que tem na conta");
                    }else {
                        conta.sacar(saque);
                        System.out.println("seu saldo é de: " +conta.exibirSaldo());
                    }
                        break;

                        case 3:
                            System.out.println("seu saldo é " + conta.exibirSaldo());
                            break;
            }
            System.out.println("1 - Depositar\n" +
                    "2 - Sacar\n" +
                    "3 - Ver saldo\n" +
                    "0 - Sair");
            opcao = input.nextInt();
        }



    }
    }
