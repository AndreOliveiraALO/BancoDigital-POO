package entities;

public abstract class Conta implements IConta { 

    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;
        
    public Conta(Cliente cliente){
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
    }

    @Override 
    public void sacar(double valor){
        if (valor <= 0)
            throw new IllegalArgumentException("Valor deve ser positivo");
        else if (valor > saldo) 
            throw new IllegalArgumentException("Saldo insuficiente");         
        else
            this.saldo -= valor;                 
    }

    @Override
    public void depositar(double valor){
        if (valor <= 0)
            throw new IllegalArgumentException("Valor dever ser positivo");
        else 
            this.saldo += valor;    
    }

    @Override
    public void transferir(double valor, IConta contaDestino){
        this.sacar(valor);
        contaDestino.depositar(valor);
    }

    protected void imprimirInfosComuns() {
        System.out.printf("Agência: %d%n", this.agencia);
        System.out.printf("Número: %d%n", this.numero);
        System.out.printf("Titular: %s%n", this.cliente.getNome());
        System.out.printf("CPF: %s%n", this.cliente.getCpf());
        System.out.printf("Saldo: %.2f%n", this.saldo);        
    }

}
