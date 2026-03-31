

public class ContaCorrente extends Conta {

    public ContaCorrente(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    public void cobrarTaxa() {
        saldo -= 5;
        System.out.println("Taxa de manutenção cobrada!");
    }
}