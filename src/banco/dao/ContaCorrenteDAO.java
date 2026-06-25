package banco.dao;

import banco.model.ContaCorrente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContaCorrenteDAO {
    
    public void inserir(ContaCorrente conta) throws SQLException {
        String sql = "INSERT INTO conta_corrente (id_cliente, numero_conta, digito, saldo, limite, taxa_manutencao, data_abertura, ativa) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, conta.getIdCliente());
            pstmt.setString(2, conta.getNumeroConta());
            pstmt.setString(3, conta.getDigito());
            pstmt.setDouble(4, conta.getSaldo());
            pstmt.setDouble(5, conta.getLimite());
            pstmt.setDouble(6, conta.getTaxaManutencao());
            pstmt.setTimestamp(7, Timestamp.valueOf(conta.getDataAbertura()));
            pstmt.setBoolean(8, conta.isAtiva());
            
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    conta.setId(rs.getInt(1));
                }
            }
        }
    }
    
    public ContaCorrente buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM conta_corrente WHERE id = ?";
        try (Connection conn = ConexaoDB.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extrairContaCorrente(rs);
                }
            }
        }
        return null;
    }
    
    public List<ContaCorrente> buscarPorIdCliente(int idCliente) throws SQLException {
        List<ContaCorrente> contas = new ArrayList<>();
        String sql = "SELECT * FROM conta_corrente WHERE id_cliente = ?";
        try (Connection conn = ConexaoDB.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCliente);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    contas.add(extrairContaCorrente(rs));
                }
            }
        }
        return contas;
    }
    
    public List<ContaCorrente> listarTodas() throws SQLException {
        List<ContaCorrente> contas = new ArrayList<>();
        String sql = "SELECT * FROM conta_corrente";
        try (Connection conn = ConexaoDB.obterConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                contas.add(extrairContaCorrente(rs));
            }
        }
        return contas;
    }
    
    public void atualizar(ContaCorrente conta) throws SQLException {
        String sql = "UPDATE conta_corrente SET saldo = ?, limite = ?, taxa_manutencao = ?, ativa = ? WHERE id = ?";
        try (Connection conn = ConexaoDB.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, conta.getSaldo());
            pstmt.setDouble(2, conta.getLimite());
            pstmt.setDouble(3, conta.getTaxaManutencao());
            pstmt.setBoolean(4, conta.isAtiva());
            pstmt.setInt(5, conta.getId());
            pstmt.executeUpdate();
        }
    }
    
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM conta_corrente WHERE id = ?";
        try (Connection conn = ConexaoDB.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
    
    private ContaCorrente extrairContaCorrente(ResultSet rs) throws SQLException {
        ContaCorrente conta = new ContaCorrente();
        conta.setId(rs.getInt("id"));
        conta.setIdCliente(rs.getInt("id_cliente"));
        conta.setNumeroConta(rs.getString("numero_conta"));
        conta.setDigito(rs.getString("digito"));
        conta.setSaldo(rs.getDouble("saldo"));
        conta.setLimite(rs.getDouble("limite"));
        conta.setTaxaManutencao(rs.getDouble("taxa_manutencao"));
        Timestamp ts = rs.getTimestamp("data_abertura");
        if (ts != null) {
            conta.setDataAbertura(ts.toLocalDateTime());
        }
        conta.setAtiva(rs.getBoolean("ativa"));
        return conta;
    }
}
