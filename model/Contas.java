package model;

public class Contas {
    
    private int numero;
    private String titular;
    private double saldo;

    public Contas(int numero, String titular){
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;,
    }

    public void depositar(double valor) {
        if (valor > 0){
            saldo = saldo + valor;
        }
    }

    public void sacar(double valor){
        if(valor > 0 && saldo <= valor){
            saldo -= valor; 
        }
    }
}
