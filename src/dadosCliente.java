import java.util.Scanner;

public class dadosCliente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome = "Arthur";
        String tipoConta = "Corrente";git
        double saldo = 2500;
        int opcao = 0;

        System.out.printf("****************************");
        System.out.println("\nNome da Conta: " + nome);
        System.out.println("Tipo de Conta: " + tipoConta);
        System.out.println("Saldo: " + saldo);
        System.out.printf("\n****************************");

        String menu = """
                *** Digite sua opção
                1 - Consultar saldo
                2 - Transferir valor
                3 - Receber valor
                4 - Sair
                """;


        while (opcao != 4) {
            System.out.println(menu);
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("O saldo atualizado é: " + saldo);

            }else if (opcao == 2) {
                System.out.println("Qual valor que deseja transferir?");
                double valor = sc.nextDouble();
                if (valor > saldo) {
                    System.out.println("Saldo insuficiente!");
                } else {
                    saldo -= valor;
                    System.out.println("Saldo atualizado com sucesso!");
                }
            } else if (opcao == 3) {
                System.out.println("Valor recebido: " + saldo);
                double valor = sc.nextDouble();
                saldo += valor;
                System.out.println("Novo saldo: " +saldo);
            } else if (opcao != 4) {
                System.out.println("Opção invalida!");

            }

            }

            }

        }








