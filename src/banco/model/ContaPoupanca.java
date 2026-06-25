package banco.model;

import java.time.LocalDateTime;

public class ContaPoupanca extends ContaBancaria {
    
    private double taxaRendimento;
    private LocalDateTime dataUltimoRendimento;
    
    public ContaPoupanca() {
    }
    
    public ContaPoupanca(int idCliente, String numeroConta, String digito, double saldo, double limite) {
        super(idCliente, numeroConta, digito, saldo, limite);
        this.taxaRendimento = 0.5; // Taxa padrão (0.5% ao mês)
        this.dataUltimoRendimento = LocalDateTime.now();
    }
    
    public ContaPoupanca(int idCliente, String numeroConta, String digito, double saldo, double limite, double taxaRendimento) {
        super(idCliente, numeroConta, digito, saldo, limite);
        this.taxaRendimento = taxaRendimento;
        this.dataUltimoRendimento = LocalDateTime.now();
    }
    
    @Override
    public void depositar(double valor) {
        if (valor > 0 && ativa) {
            saldo += valor;
        }
    }
    
    @Override
    public void sacar(double valor) {
        if (valor > 0 && ativa && saldo >= valor) {
            saldo -= valor;
        }
    }
    
    @Override
    public double consultarSaldo() {
        return saldo;
    }
    
    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }
    
    public double getTaxaRendimento() {
        return taxaRendimento;
    }
    
    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }
    
    public LocalDateTime getDataUltimoRendimento() {
        return dataUltimoRendimento;
    }
    
    public void setDataUltimoRendimento(LocalDateTime dataUltimoRendimento) {
        this.dataUltimoRendimento = dataUltimoRendimento;
    }
    
    public void aplicarRendimento() {
        if (ativa && saldo > 0) {
            double rendimento = saldo * (taxaRendimento / 100.0);
            saldo += rendimento;
            dataUltimoRendimento = LocalDateTime.now();
        }
    }
    
    @Override
    public String toString() {
        return "ContaPoupanca{" +
                "id=" + id +
                ", idCliente=" + idCliente +
                ", numeroConta='" + numeroConta + '\'' +
                ", digito='" + digito + '\'' +
                ", saldo=" + saldo +
                ", limite=" + limite +
                ", taxaRendimento=" + taxaRendimento +
                ", dataAbertura=" + dataAbertura +
                ", ativa=" + ativa +
                '}';
    }
}
