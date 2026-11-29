import java.util.InputMismatchException;
import java.util.Scanner;

public class ContaBancaria {

    private static final String MENU = """
                \n
                *** Digite sua opção ***
                1 - Consultar Saldo
                2 - Transferir Valor
                3 - Receber Valor
                4 - Sair
                """;

    static void main() {

        Cliente cliente = new Cliente("Albert Einstein", "Corrente", 3599.99);
        cliente.exibirDados();

        int opcao = 0;
        Scanner leitura = new Scanner(System.in);

        while (opcao != 4) {
            System.out.println(MENU);
            try {
                System.out.print("Opção: ");
                opcao = leitura.nextInt();
            }
            catch (InputMismatchException ime) {
                opcao = 0;
                leitura = new Scanner(System.in);
            }

            switch(opcao){
                case 1:
                    cliente.exibirSaldo();
                    break;
                case 2:
                    try{
                        System.out.print("Informe o valor a ser transferido: ");
                        double valorTransferido = leitura.nextDouble();
                        cliente.transferirSaldo(valorTransferido);
                    }
                    catch (InputMismatchException ime) {
                        System.out.println("Valor informado é inválido. Tente novamente");
                        leitura = new Scanner(System.in);
                    }
                    break;
                case 3:
                    try{
                        System.out.print("Informe o valor a ser recebido: ");
                        double valorRecebido = leitura.nextDouble();
                        cliente.receberSaldo(valorRecebido);
                        break;
                    }
                    catch (InputMismatchException ime) {
                        System.out.println("Valor informado é inválido. Tente novamente");
                        leitura = new Scanner(System.in);
                    }
                case 4:
                    System.out.println("Operação finalizada pelo cliente");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente");
            }
        }
    }
}
