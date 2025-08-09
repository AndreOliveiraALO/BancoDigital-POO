package entities;

import lombok.Getter;

@Getter
public abstract class Conta implements IConta { 

    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;
        
    /*public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }*/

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

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + agencia;
        result = prime * result + numero;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Conta other = (Conta) obj;
        if (agencia != other.agencia)
            return false;
        if (numero != other.numero)
            return false;
        return true;
    }

}
