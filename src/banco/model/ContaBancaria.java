package banco.model;

import java.time.LocalDateTime;

public abstract class ContaBancaria {
    
    protected int id;
    protected int idCliente;
    protected String numeroConta;
    protected String digito;
    protected double saldo;
    protected double limite;
    protected LocalDateTime dataAbertura;
    protected boolean ativa;
    
    public ContaBancaria() {
    }
    
    public ContaBancaria(int idCliente, String numeroConta, String digito, double saldo, double limite) {
        this.idCliente = idCliente;
        this.numeroConta = numeroConta;
        this.digito = digito;
        this.saldo = saldo;
        this.limite = limite;
        this.dataAbertura = LocalDateTime.now();
        this.ativa = true;
    }
    
    public abstract void depositar(double valor);
    
    public abstract void sacar(double valor);
    
    public abstract double consultarSaldo();
    
    public abstract String getTipoConta();
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getNumeroConta() {
        return numeroConta;
    }
    
    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }
    
    public String getDigito() {
        return digito;
    }
    
    public void setDigito(String digito) {
        this.digito = digito;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public double getLimite() {
        return limite;
    }
    
    public void setLimite(double limite) {
        this.limite = limite;
    }
    
    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }
    
    public void setDataAbertura(LocalDateTime dataAbertura) {
        this.dataAbertura = dataAbertura;
    }
    
    public boolean isAtiva() {
        return ativa;
    }
    
    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }
}
