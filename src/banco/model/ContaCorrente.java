package banco.model;
[package banco.model;

public class ContaCorrente extends ContaBancaria {
    
    private double taxaManutencao;
    
    public ContaCorrente() {
    }
    
    public ContaCorrente(int idCliente, String numeroConta, String digito, double saldo, double limite) {
        super(idCliente, numeroConta, digito, saldo, limite);
        this.taxaManutencao = 10.0; // Taxa padrÃ£o
    }
    
    public ContaCorrente(int idCliente, String numeroConta, String digito, double saldo, double limite, double taxaManutencao) {
        super(idCliente, numeroConta, digito, saldo, limite);
        this.taxaManutencao = taxaManutencao;
    }
    
    @Override
    public void depositar(double valor) {
        if (valor > 0 && ativa) {
            saldo += valor;
        }
    }
    
    @Override
    public void sacar(double valor) {
        if (valor > 0 && ativa && (saldo + limite) >= valor) {
            saldo -= valor;
        }
    }
    
    @Override
    public double consultarSaldo() {
        return saldo;
    }
    
    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }
    
    public double getTaxaManutencao() {
        return taxaManutencao;
    }
    
    public void setTaxaManutencao(double taxaManutencao) {
        this.taxaManutencao = taxaManutencao;
    }
    
    public void cobrarManutencao() {
        if (ativa && saldo >= taxaManutencao) {
            saldo -= taxaManutencao;
        }
    }
    
    @Override
    public String toString() {
        return "ContaCorrente{" +
                "id=" + id +
                ", idCliente=" + idCliente +
                ", numeroConta='" + numeroConta + '\'' +
                ", digito='" + digito + '\'' +
                ", saldo=" + saldo +
                ", limite=" + limite +
                ", taxaManutencao=" + taxaManutencao +
                ", dataAbertura=" + dataAbertura +
                ", ativa=" + ativa +
                '}';
    }
}

