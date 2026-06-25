package banco.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConexaoDB {
    
    private static Connection conexao;
    private static String url;
    private static String usuario;
    private static String senha;
    
    static {
        carregarConfiguracao();
    }
    
    private static void carregarConfiguracao() {
        Properties props = new Properties();
        try (InputStream input = ConexaoDB.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new IOException("Arquivo db.properties não encontrado.");
            }
            props.load(input);
            url = props.getProperty("db.url");
            usuario = props.getProperty("db.user");
            senha = props.getProperty("db.password");
        } catch (IOException e) {
            System.err.println("Erro ao carregar configuração do banco: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static Connection obterConexao() throws SQLException {
        if (conexao == null || conexao.isClosed()) {
            conexao = DriverManager.getConnection(url, usuario, senha);
        }
        return conexao;
    }
    
    public static void fecharConexao() throws SQLException {
        if (conexao != null && !conexao.isClosed()) {
            conexao.close();
        }
    }
}
