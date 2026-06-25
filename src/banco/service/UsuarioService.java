package banco.service;

import banco.model.Usuario;
import banco.dao.UsuarioDAO;
import java.sql.SQLException;
import java.util.List;

public class UsuarioService {
    
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    
    public void criarUsuario(String nome, String email, String senha) throws SQLException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }
        if (senha == null || senha.length() < 6) {
            throw new IllegalArgumentException("Senha deve ter pelo menos 6 caracteres");
        }
        
        if (usuarioDAO.buscarPorEmail(email) != null) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        
        Usuario usuario = new Usuario(nome, email, senha);
        usuarioDAO.inserir(usuario);
    }
    
    public Usuario autenticar(String email, String senha) throws SQLException {
        if (email == null || senha == null) {
            throw new IllegalArgumentException("Email e senha são obrigatórios");
        }
        
        Usuario usuario = usuarioDAO.buscarPorEmail(email);
        if (usuario != null && usuario.getSenha().equals(senha)) {
            return usuario;
        }
        return null;
    }
    
    public Usuario obterPorId(int id) throws SQLException {
        return usuarioDAO.buscarPorId(id);
    }
    
    public List<Usuario> listar() throws SQLException {
        return usuarioDAO.listarTodos();
    }
    
    public void atualizar(Usuario usuario) throws SQLException {
        if (usuario.getId() <= 0) {
            throw new IllegalArgumentException("Usuário deve ter um ID válido");
        }
        usuarioDAO.atualizar(usuario);
    }
    
    public void deletar(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        usuarioDAO.deletar(id);
    }
}
