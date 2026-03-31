

public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    public void renderJuros() {
        saldo += saldo * 0.02;
        System.out.println("Juros aplicados!");
    }
}