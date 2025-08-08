

public class Conta implements IConta { 

    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    protected int agencia;
    protected int numero;
    protected double saldo;
        
    public Conta(){
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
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

}
