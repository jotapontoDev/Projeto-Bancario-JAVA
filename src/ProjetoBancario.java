public class ProjetoBancario {

    public static void main(String[] args) {

        ContaBancaria c1 = new ContaBancaria(
                12345,
                "João",
                "Conta Corrente"
        );

        c1.estadoAtual();

        c1.abrirConta();

        c1.depositar(789);

        c1.sacar(567);

        c1.valorMensal();

        c1.estadoAtual();

    }
}
