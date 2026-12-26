
public class ContaBancaria {

    private int numConta;
    private String tipo;
    private String dono;
    private double saldo;
    private boolean status = false;

    // Métodos acessores

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public int getNumConta() {
        return numConta;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public String getDono() {
        return dono;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    // Construtor

    public ContaBancaria(int numConta, String dono, String tipo) {
        this.numConta = numConta;
        this.dono = dono;
        this.tipo = tipo;
        this.saldo = 0;
        this.status = false;
    }

    // Abrir conta

    public void abrirConta() {

        if (status == true) {
            System.out.println("Conta já está aberta!");

        } else {

            switch (tipo.toLowerCase()) {

                case "conta corrente":
                case "cc":

                    saldo += 50.0;
                    status = true;
                    System.out.println("Conta criada com sucesso!");
                    System.out.println("Saldo atual: " + saldo);
                    break;

                case "conta poupança":
                case "cp":

                    saldo += 150.0;
                    status = true;
                    System.out.println("Conta criada com sucesso!");
                    System.out.println("Saldo atual: " + saldo);
                    break;

                default:
                    System.out.println("Tipo de conta inválido!");
                    break;
            }
        }
    }

    // Fechar conta

    public void fecharConta() {

        if (status == false) {
            System.out.println("A conta já está fechada!");

        } else if (saldo == 0) {

            status = false;
            System.out.println("Conta fechada!");

        } else {

            System.out.println("Você ainda possui saldo na conta!");
            System.out.println("Saldo atual: " + saldo);
        }
    }

    // Depositar

    public void depositar(double valor) {

        if (!status) {
            System.out.println("Sua conta está fechada!");
            return;
        }

        if (valor <= 0) {
            System.out.println("Valor inválido!");
            return;
        }

        saldo += valor;

        System.out.println("Depósito no valor de " + valor + " concluído!");
        System.out.println("Saldo atual: " + saldo);
    }

    // Sacar

    public void sacar(double valor) {

        if (!status) {
            System.out.println("Sua conta está fechada!");
            return;
        }

        if (valor <= 0 || valor > saldo) {
            System.out.println("Valor para saque inválido!");
            return;
        }

        saldo -= valor;

        System.out.println("Saque de " + valor + " realizado com sucesso!");
        System.out.println("Saldo atual: " + saldo);
    }

    // Mensalidade

    public void valorMensal() {

        if (!status) {
            System.out.println("Você não possui uma conta aberta!");
            return;
        }

        switch (tipo.toLowerCase()) {

            case "conta corrente":
            case "cc":

                if (saldo >= 12.00) {
                    saldo -= 12.00;
                    System.out.println("Mensalidade de R$ 12,00 paga!");
                } else {
                    System.out.println("Você não tem saldo suficiente!");
                }
                break;

            case "conta poupança":
            case "cp":

                if (saldo >= 20.00) {
                    saldo -= 20.00;
                    System.out.println("Mensalidade de R$ 20,00 paga!");
                } else {
                    System.out.println("Você não tem saldo suficiente!");
                }
                break;

            default:
                System.out.println("Tipo de conta inválido!");
                break;
        }
    }

    // Estado atual da conta

    public void estadoAtual() {

        System.out.println("=======================================");
        System.out.println("          ESTADO DA CONTA");
        System.out.println("=======================================");

        System.out.println("Número da conta: " + numConta);
        System.out.println("Titular: " + dono);
        System.out.println("Tipo: " + tipo);
        System.out.println("Saldo: R$ " + saldo);

        if (status) {
            System.out.println("Status: Conta aberta");
        } else {
            System.out.println("Status: Conta fechada");
        }

        System.out.println("=======================================");
    }

}