package banco.dao;

import banco.model.Transacao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransacaoDAO {
    
    public void inserir(Transacao transacao) throws SQLException {
        String sql = "INSERT INTO transacao (id_conta, tipo, valor, saldo_anterior, saldo_atual, descricao, data_transacao) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, transacao.getIdConta());
            pstmt.setString(2, transacao.getTipo());
            pstmt.setDouble(3, transacao.getValor());
            pstmt.setDouble(4, transacao.getSaldoAnterior());
            pstmt.setDouble(5, transacao.getSaldoAtual());
            pstmt.setString(6, transacao.getDescricao());
            pstmt.setTimestamp(7, Timestamp.valueOf(transacao.getDataTransacao()));
            
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    transacao.setId(rs.getInt(1));
                }
            }
        }
    }
    
    public Transacao buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM transacao WHERE id = ?";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extrairTransacao(rs);
                }
            }
        }
        return null;
    }
    
    public List<Transacao> buscarPorIdConta(int idConta) throws SQLException {
        List<Transacao> transacoes = new ArrayList<>();
        String sql = "SELECT * FROM transacao WHERE id_conta = ? ORDER BY data_transacao DESC";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idConta);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    transacoes.add(extrairTransacao(rs));
                }
            }
        }
        return transacoes;
    }
    
    public List<Transacao> listarTodas() throws SQLException {
        List<Transacao> transacoes = new ArrayList<>();
        String sql = "SELECT * FROM transacao ORDER BY data_transacao DESC";
        try (Connection conn = ConexaoDB.obterConexao();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                transacoes.add(extrairTransacao(rs));
            }
        }
        return transacoes;
    }
    
    public List<Transacao> buscarPorTipo(String tipo) throws SQLException {
        List<Transacao> transacoes = new ArrayList<>();
        String sql = "SELECT * FROM transacao WHERE tipo = ? ORDER BY data_transacao DESC";
        try (Connection conn = ConexaoDB.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, tipo);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    transacoes.add(extrairTransacao(rs));
                }
            }
        }
        return transacoes;
    }
    
    private Transacao extrairTransacao(ResultSet rs) throws SQLException {
        Transacao transacao = new Transacao();
        transacao.setId(rs.getInt("id"));
        transacao.setIdConta(rs.getInt("id_conta"));
        transacao.setTipo(rs.getString("tipo"));
        transacao.setValor(rs.getDouble("valor"));
        transacao.setSaldoAnterior(rs.getDouble("saldo_anterior"));
        transacao.setSaldoAtual(rs.getDouble("saldo_atual"));
        transacao.setDescricao(rs.getString("descricao"));
        Timestamp ts = rs.getTimestamp("data_transacao");
        if (ts != null) {
            transacao.setDataTransacao(ts.toLocalDateTime());
        }
        return transacao;
    }
}
