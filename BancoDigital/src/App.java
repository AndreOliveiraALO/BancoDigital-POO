import entities.*;

public class App {
    public static void main(String[] args) throws Exception {
        Cliente joao = new Cliente("01234567890", "João Silva", "joao@email.com", "123456789");
        Conta cc = new ContaCorrente(joao);
        cc.depositar(1000);
        Conta cp = new ContaPoupanca(joao);
        
        cc.transferir(500, cp);
        cp.sacar(200);

        cc.imprimirExtrato();
        cp.imprimirExtrato();
    }
}
