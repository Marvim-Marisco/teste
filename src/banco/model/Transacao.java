package banco.model;

import java.time.LocalDateTime;

public class Transacao {
    
    private int id;
    private int idConta;
    private String tipo;
    private double valor;
    private double saldoAnterior;
    private double saldoAtual;
    private String descricao;
    private LocalDateTime dataTransacao;
    
    public Transacao() {
    }
    
    public Transacao(int idConta, String tipo, double valor, double saldoAnterior, double saldoAtual, String descricao) {
        this.idConta = idConta;
        this.tipo = tipo;
        this.valor = valor;
        this.saldoAnterior = saldoAnterior;
        this.saldoAtual = saldoAtual;
        this.descricao = descricao;
        this.dataTransacao = LocalDateTime.now();
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getIdConta() {
        return idConta;
    }
    
    public void setIdConta(int idConta) {
        this.idConta = idConta;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public double getValor() {
        return valor;
    }
    
    public void setValor(double valor) {
        this.valor = valor;
    }
    
    public double getSaldoAnterior() {
        return saldoAnterior;
    }
    
    public void setSaldoAnterior(double saldoAnterior) {
        this.saldoAnterior = saldoAnterior;
    }
    
    public double getSaldoAtual() {
        return saldoAtual;
    }
    
    public void setSaldoAtual(double saldoAtual) {
        this.saldoAtual = saldoAtual;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public LocalDateTime getDataTransacao() {
        return dataTransacao;
    }
    
    public void setDataTransacao(LocalDateTime dataTransacao) {
        this.dataTransacao = dataTransacao;
    }
    
    @Override
    public String toString() {
        return "Transacao{" +
                "id=" + id +
                ", idConta=" + idConta +
                ", tipo='" + tipo + '\'' +
                ", valor=" + valor +
                ", saldoAnterior=" + saldoAnterior +
                ", saldoAtual=" + saldoAtual +
                ", descricao='" + descricao + '\'' +
                ", dataTransacao=" + dataTransacao +
                '}';
    }
}
