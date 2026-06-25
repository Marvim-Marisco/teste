package banco.app;

import java.awt.HeadlessException;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.FlywayException;

import javax.swing.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SistemaBanco {
    
    private static final Logger logger = Logger.getLogger(SistemaBanco.class.getName());
    private static final String VERSAO_APP = "1.0";
    private static final String NOME_APP = "Sistema Bancário";
    
    public static void main(String[] args) {
        configurarLookAndFeel();
        
        SwingUtilities.invokeLater(() -> {
            try {
                logger.info("Iniciando " + NOME_APP + " v" + VERSAO_APP);
                
                executarMigracoes();
                logger.info("Migrações do banco de dados completadas com sucesso");
                
                exibirTelaLogin();
                
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Erro ao inicializar a aplicação", e);
                mostrarErroFatal("Erro na Inicialização", 
                    "Não foi possível iniciar a aplicação.\n\n" + e.getMessage());
            }
        });
    }
    
    private static void configurarLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            logger.warning("Não foi possível configurar o look and feel nativo: " + e.getMessage());
        }
    }
    
    private static void executarMigracoes() {
        try {
            Properties props = carregarConfiguracao();
            
            String url = props.getProperty("db.url");
            String usuario = props.getProperty("db.user");
            String senha = props.getProperty("db.password");
            
            if (url == null || usuario == null || senha == null) {
                throw new RuntimeException("Propriedades do banco de dados não configuradas corretamente");
            }
            
            logger.info(() -> "Conectando ao banco de dados: " + url);
            
            Flyway flyway = Flyway.configure()
                    .dataSource(url, usuario, senha)
                    .locations("classpath:db/migration")
                    .load();
            
            flyway.migrate();
            logger.info("Migrações Flyway executadas com sucesso");
            
        } catch (FlywayException e) {
            throw new RuntimeException("Erro ao executar migrações Flyway: " + e.getMessage(), e);
        }
    }
    
    private static Properties carregarConfiguracao() {
        Properties props = new Properties();
        try (InputStream input = SistemaBanco.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            
            if (input == null) {
                throw new IOException("Arquivo db.properties não encontrado no classpath");
            }
            
            props.load(input);
            logger.info("Configurações do banco de dados carregadas");
            return props;
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar configuração do banco de dados: " + e.getMessage(), e);
        }
    }
    
    private static void exibirTelaLogin() {
        try {
            logger.info("Abrindo tela de login");
            
            JFrame frame = new JFrame(NOME_APP + " v" + VERSAO_APP);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            
            JPanel painelPrincipal = new JPanel();
            painelPrincipal.setLayout(new BoxLayout(painelPrincipal, BoxLayout.Y_AXIS));
            
            JLabel labelTitulo = new JLabel(NOME_APP);
            labelTitulo.setFont(labelTitulo.getFont().deriveFont(24f));
            labelTitulo.setHorizontalAlignment(JLabel.CENTER);
            
            JPanel painelLogin = new JPanel();
            painelLogin.setLayout(new BoxLayout(painelLogin, BoxLayout.Y_AXIS));
            painelLogin.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            
            JLabel labelEmail = new JLabel("Email:");
            JTextField campoEmail = new JTextField(30);
            
            JLabel labelSenha = new JLabel("Senha:");
            JPasswordField campoSenha = new JPasswordField(30);
            
            JPanel painelBotoes = new JPanel();
            JButton btnLogin = new JButton("Login");
            JButton btnCancelar = new JButton("Cancelar");
            
            painelBotoes.add(btnLogin);
            painelBotoes.add(btnCancelar);
            
            btnLogin.addActionListener(e -> {
                String email = campoEmail.getText();
                String senha = new String(campoSenha.getPassword());
                
                if (email.isEmpty() || senha.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, 
                        "Email e senha são obrigatórios", 
                        "Aviso", 
                        JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                logger.info(() -> "Tentativa de login para: " + email);
                JOptionPane.showMessageDialog(frame, 
                    "Login realizado com sucesso!\nEmail: " + email, 
                    "Sucesso", 
                    JOptionPane.INFORMATION_MESSAGE);
            });
            
            btnCancelar.addActionListener(e -> {
                frame.dispose();
                System.exit(0);
            });
            
            painelLogin.add(Box.createVerticalStrut(10));
            painelLogin.add(labelEmail);
            painelLogin.add(campoEmail);
            painelLogin.add(Box.createVerticalStrut(10));
            painelLogin.add(labelSenha);
            painelLogin.add(campoSenha);
            painelLogin.add(Box.createVerticalStrut(20));
            painelLogin.add(painelBotoes);
            
            painelPrincipal.add(Box.createVerticalStrut(10));
            painelPrincipal.add(labelTitulo);
            painelPrincipal.add(Box.createVerticalStrut(20));
            painelPrincipal.add(painelLogin);
            
            frame.add(painelPrincipal);
            frame.pack();
            frame.setVisible(true);
            
        } catch (HeadlessException e) {
            logger.log(Level.SEVERE, "Erro ao exibir tela de login", e);
            mostrarErroFatal("Erro na Tela de Login", e.getMessage());
        }
    }
    
    private static void mostrarErroFatal(String titulo, String mensagem) {
        JOptionPane.showMessageDialog(
                null,
                mensagem,
                titulo + " - Erro Fatal",
                JOptionPane.ERROR_MESSAGE
        );
        logger.severe(() -> "Erro fatal: " + titulo + " - " + mensagem);
        System.exit(1);
    }

    public static String obterVersao() {
        return VERSAO_APP;
    }
    
    public static String obterNomeApp() {
        return NOME_APP;
    }
}
