import entities.*;

public class App {
    public static void main(String[] args) throws Exception {
        try{
            Banco banco = new Banco("Santander", "00000000123132"); 
            Cliente joao = new Cliente("01234567890", "João Silva", "joao@email.com", "123456789");
            Conta cc1 = new ContaCorrente(joao);
            cc1.depositar(1000);
            Conta cp1 = new ContaPoupanca(joao);
            cc1.transferir(500, cp1);
            cp1.sacar(200);

            cc1.imprimirExtrato();
            cp1.imprimirExtrato();

            Cliente andre = new Cliente("00987654321", "André Luiz", "andre@email.com", "987654321");
            Conta cc2 = new ContaCorrente(andre);
            cc2.depositar(2000);
            cc2.imprimirExtrato();

            Cliente maria = new Cliente("001234589", "Maria Luz", "Maria@email.com", "75895431");
            Conta cp2 = new ContaPoupanca(maria);
            cp2.depositar(2000);
            cp2.imprimirExtrato(); 

            banco.adicionarConta(cc1);
            banco.adicionarConta(cp1);
            banco.adicionarConta(cc2);
            //banco.adicionarConta(cc2); caso queira testar a add a mesma conta.
            banco.adicionarConta(cp2);
            banco.listaCliente();
        }
        catch (IllegalArgumentException e){
            System.out.println("Erro de argumento: "+e.getMessage());
        }
        catch(Exception e){
            System.out.println("Erro inesperado: "+e.getMessage());
        }
        finally{
            System.out.println("Programa finalizado.");
        }
    }
}
