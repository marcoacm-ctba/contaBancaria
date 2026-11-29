public class Cliente {

    private String nomeCliente;
    private  String tipoConta;
    private double saldo;

    public Cliente(String nomeCliente, String tipoConta, double saldo) {
        this.nomeCliente = nomeCliente;
        this.tipoConta = tipoConta;
        this.saldo = saldo;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void exibirDados() {
        String exibirDadosCliente = """
                ******************************************
                Nome do Cliente: %s
                Tipo de Conta: %s
                Saldo atual: R$ %.2f
                ******************************************
                """.formatted(nomeCliente, tipoConta,saldo);

        System.out.println(exibirDadosCliente);
    }

    public void exibirSaldo() {
        System.out.println("Saldo Atual: R$ "+saldo);
    }

    public void transferirSaldo(double valorTransferido) {
        saldo -= valorTransferido;
        exibirSaldo();
    }

    public void receberSaldo(double valorRecebido) {
        saldo += valorRecebido;
        exibirSaldo();
    }
}
