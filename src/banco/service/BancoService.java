package banco.service;

import banco.model.Cliente;
import banco.model.ContaCorrente;
import banco.model.ContaPoupanca;
import banco.dao.ClienteDAO;
import banco.dao.ContaCorrenteDAO;
import banco.dao.ContaPoupancaDAO;
import java.sql.SQLException;
import java.util.List;

public class BancoService {
    
    private ClienteDAO clienteDAO = new ClienteDAO();
    private ContaCorrenteDAO contaCorrenteDAO = new ContaCorrenteDAO();
    private ContaPoupancaDAO contaPoupancaDAO = new ContaPoupancaDAO();
    
    public void cadastrarCliente(String nome, String cpf, String email, String telefone, String endereco) throws SQLException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if (cpf == null || !validarCPF(cpf)) {
            throw new IllegalArgumentException("CPF inválido");
        }
        if (clienteDAO.buscarPorCpf(cpf) != null) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }
        
        Cliente cliente = new Cliente(nome, cpf, email, telefone, endereco);
        clienteDAO.inserir(cliente);
    }
    
    public Cliente obterClientePorId(int id) throws SQLException {
        return clienteDAO.buscarPorId(id);
    }
    
    public Cliente obterClientePorCpf(String cpf) throws SQLException {
        return clienteDAO.buscarPorCpf(cpf);
    }
    
    public List<Cliente> listarClientes() throws SQLException {
        return clienteDAO.listarTodos();
    }
    
    public void atualizarCliente(Cliente cliente) throws SQLException {
        if (cliente.getId() <= 0) {
            throw new IllegalArgumentException("Cliente deve ter um ID válido");
        }
        clienteDAO.atualizar(cliente);
    }
    
    public void deletarCliente(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        clienteDAO.deletar(id);
    }
    
    public void criarContaCorrente(int idCliente, String numeroConta, String digito) throws SQLException {
        if (idCliente <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido");
        }
        Cliente cliente = clienteDAO.buscarPorId(idCliente);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }
        
        ContaCorrente conta = new ContaCorrente(idCliente, numeroConta, digito, 0, 1000);
        contaCorrenteDAO.inserir(conta);
    }
    
    public void depositarContaCorrente(int idConta, double valor) throws SQLException {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        ContaCorrente conta = contaCorrenteDAO.buscarPorId(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }
        if (!conta.isAtiva()) {
            throw new IllegalArgumentException("Conta inativa");
        }
        
        conta.depositar(valor);
        contaCorrenteDAO.atualizar(conta);
    }
    
    public void sacarContaCorrente(int idConta, double valor) throws SQLException {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        ContaCorrente conta = contaCorrenteDAO.buscarPorId(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }
        if (!conta.isAtiva()) {
            throw new IllegalArgumentException("Conta inativa");
        }
        if ((conta.getSaldo() + conta.getLimite()) < valor) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        
        conta.sacar(valor);
        contaCorrenteDAO.atualizar(conta);
    }
    
    public double consultarSaldoContaCorrente(int idConta) throws SQLException {
        ContaCorrente conta = contaCorrenteDAO.buscarPorId(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }
        return conta.consultarSaldo();
    }
    
    public List<ContaCorrente> listarContasCorrenteCliente(int idCliente) throws SQLException {
        return contaCorrenteDAO.buscarPorIdCliente(idCliente);
    }
    
    public void cobrarManutencaoContaCorrente(int idConta) throws SQLException {
        ContaCorrente conta = contaCorrenteDAO.buscarPorId(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }
        conta.cobrarManutencao();
        contaCorrenteDAO.atualizar(conta);
    }
    
    public void criarContaPoupanca(int idCliente, String numeroConta, String digito) throws SQLException {
        if (idCliente <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido");
        }
        Cliente cliente = clienteDAO.buscarPorId(idCliente);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }
        
        ContaPoupanca conta = new ContaPoupanca(idCliente, numeroConta, digito, 0, 0);
        contaPoupancaDAO.inserir(conta);
    }
    
    public void depositarContaPoupanca(int idConta, double valor) throws SQLException {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        ContaPoupanca conta = contaPoupancaDAO.buscarPorId(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }
        if (!conta.isAtiva()) {
            throw new IllegalArgumentException("Conta inativa");
        }
        
        conta.depositar(valor);
        contaPoupancaDAO.atualizar(conta);
    }
    
    public void sacarContaPoupanca(int idConta, double valor) throws SQLException {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        ContaPoupanca conta = contaPoupancaDAO.buscarPorId(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }
        if (!conta.isAtiva()) {
            throw new IllegalArgumentException("Conta inativa");
        }
        if (conta.getSaldo() < valor) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        
        conta.sacar(valor);
        contaPoupancaDAO.atualizar(conta);
    }
    
    public double consultarSaldoContaPoupanca(int idConta) throws SQLException {
        ContaPoupanca conta = contaPoupancaDAO.buscarPorId(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }
        return conta.consultarSaldo();
    }
    
    public List<ContaPoupanca> listarContasPoupancaCliente(int idCliente) throws SQLException {
        return contaPoupancaDAO.buscarPorIdCliente(idCliente);
    }
    
    public void aplicarRendimentoContaPoupanca(int idConta) throws SQLException {
        ContaPoupanca conta = contaPoupancaDAO.buscarPorId(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }
        conta.aplicarRendimento();
        contaPoupancaDAO.atualizar(conta);
    }
    
    private boolean validarCPF(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            return false;
        }
        return cpf.matches("\\d{11}");
    }
}
