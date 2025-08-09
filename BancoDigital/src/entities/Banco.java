package entities;

import java.util.ArrayList;
import java.util.List;


public class Banco {

    private String nome;
    private String cnpj;
    private List<Conta> contas;

    public String getNome() {
        return nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public Banco(String nome, String cnpj){
        this.nome = nome;
        this.cnpj = cnpj;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta){
        if (conta == null)
            throw new IllegalArgumentException("Conta não pode ser nula"); 
        else if (contas.stream().anyMatch(c -> c.getNumero() == conta.getNumero() && c.getAgencia() == conta.getAgencia()))
            throw new IllegalArgumentException("Conta já existe com o número: " + conta.getNumero());
        else
            contas.add(conta);      
    }

    public void removerConta(Conta conta){
        if (conta == null)
            throw new IllegalArgumentException("Conta não pode ser nula");
        else if (!contas.remove(conta))
            throw new IllegalArgumentException("Conta não encontrada: " + conta.getNumero());

    }

    public void listaCliente(){
        System.out.println("=== Lista cliente por banco "+nome+" ===");
        // foi feito desta forma para não replicar, caso o cliente tiver conta corrente e poupança.  
        contas.stream().map(c -> c.cliente).distinct().
            forEach(cliente -> System.out.println("ID "+ cliente.getId()+
                " | Nome "+cliente.getNome()+
                " | CPF: "+cliente.getCpf()));

        /*Set<Long> clientesListados = new HashSet<>();
        for (Conta c : contas){
            Cliente cliente = c.cliente;            
            if (!clientesListados.contains(cliente.getId())) {            
                System.out.println("ID "+ cliente.getId()+
                    " | Nome "+cliente.getNome()+
                    " | CPF: "+cliente.getCpf());
                clientesListados.add(cliente.getId()); 
            }
       }*/
    }
}
