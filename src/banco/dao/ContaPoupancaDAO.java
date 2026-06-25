package banco.dao;

import banco.model.ContaPoupanca;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContaPoupancaDAO {
    
    public void inserir(ContaPoupanca conta) throws SQLException {
        String sql = "INSERT INTO conta_poupanca (id_cliente, numero_conta, digito, saldo, limite, taxa_rendimento, data_abertura, ativa, data_ultimo_rendimento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, conta.getIdCliente());
            pstmt.setString(2, conta.getNumeroConta());
            pstmt.setString(3, conta.getDigito());
            pstmt.setDouble(4, conta.getSaldo());
            pstmt.setDouble(5, conta.getLimite());
            pstmt.setDouble(6, conta.getTaxaRendimento());
            pstmt.setTimestamp(7, Timestamp.valueOf(conta.getDataAbertura()));
            pstmt.setBoolean(8, conta.isAtiva());
            pstmt.setTimestamp(9, Timestamp.valueOf(conta.getDataUltimoRendimento()));
            
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    conta.setId(rs.getInt(1));
                }
            }
        }
    }
    
    public ContaPoupanca buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM conta_poupanca WHERE id = ?";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extrairContaPoupanca(rs);
                }
            }
        }
        return null;
    }
    
    public List<ContaPoupanca> buscarPorIdCliente(int idCliente) throws SQLException {
        List<ContaPoupanca> contas = new ArrayList<>();
        String sql = "SELECT * FROM conta_poupanca WHERE id_cliente = ?";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCliente);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    contas.add(extrairContaPoupanca(rs));
                }
            }
        }
        return contas;
    }
    
    public List<ContaPoupanca> listarTodas() throws SQLException {
        List<ContaPoupanca> contas = new ArrayList<>();
        String sql = "SELECT * FROM conta_poupanca";
        try (Connection conn = ConexaoDB.obterConexao();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                contas.add(extrairContaPoupanca(rs));
            }
        }
        return contas;
    }
    
    public void atualizar(ContaPoupanca conta) throws SQLException {
        String sql = "UPDATE conta_poupanca SET saldo = ?, limite = ?, taxa_rendimento = ?, ativa = ?, data_ultimo_rendimento = ? WHERE id = ?";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, conta.getSaldo());
            pstmt.setDouble(2, conta.getLimite());
            pstmt.setDouble(3, conta.getTaxaRendimento());
            pstmt.setBoolean(4, conta.isAtiva());
            pstmt.setTimestamp(5, Timestamp.valueOf(conta.getDataUltimoRendimento()));
            pstmt.setInt(6, conta.getId());
            pstmt.executeUpdate();
        }
    }
    
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM conta_poupanca WHERE id = ?";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
    
    private ContaPoupanca extrairContaPoupanca(ResultSet rs) throws SQLException {
        ContaPoupanca conta = new ContaPoupanca();
        conta.setId(rs.getInt("id"));
        conta.setIdCliente(rs.getInt("id_cliente"));
        conta.setNumeroConta(rs.getString("numero_conta"));
        conta.setDigito(rs.getString("digito"));
        conta.setSaldo(rs.getDouble("saldo"));
        conta.setLimite(rs.getDouble("limite"));
        conta.setTaxaRendimento(rs.getDouble("taxa_rendimento"));
        Timestamp ts = rs.getTimestamp("data_abertura");
        if (ts != null) {
            conta.setDataAbertura(ts.toLocalDateTime());
        }
        conta.setAtiva(rs.getBoolean("ativa"));
        Timestamp tsRendimento = rs.getTimestamp("data_ultimo_rendimento");
        if (tsRendimento != null) {
            conta.setDataUltimoRendimento(tsRendimento.toLocalDateTime());
        }
        return conta;
    }
}
