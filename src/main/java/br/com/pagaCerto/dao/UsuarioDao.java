package br.com.pagaCerto.dao;
import br.com.pagaCerto.exception.EntidadeNaoEncontradaException;
import br.com.pagaCerto.model.Usuario;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import br.com.pagaCerto.factory.ConnectionFactory;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class UsuarioDao {
    private Connection conexao;
    public UsuarioDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    private Usuario parseUsuario(ResultSet result) throws SQLException {
        String cpf = result.getString("cpf_user");
        String nome = result.getString("nm_user");
        String email = result.getString("email_user");
        String celular = result.getString("phone_user");
        String senha = result.getString("password_user");
        return new Usuario(cpf, nome, email, celular, senha);
    }

    public void cadastrar(Usuario usuario) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("INSERT INTO T_PC_USERS (cpf_user,nm_user,email_user,phone_user,password_user) VALUES (?,?,?,?,?)");
        stm.setString(1, usuario.getCpfUsuario());
        stm.setString(2, usuario.getNmUsuario());
        stm.setString(3, usuario.getEmailUsuario());
        stm.setString(4, usuario.getCelularUsuario());
        stm.setString(5, usuario.getSenhaUsuario());
        stm.executeUpdate();

    }

    public void fecharConexao() throws SQLException {
        conexao.close();
    }


    public Usuario consultarUsuario(String cpf) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_PC_USERS WHERE cpf_user = ?");
        stm.setString(1, cpf);
        ResultSet result = stm.executeQuery();
        if (!result.next())
            throw new EntidadeNaoEncontradaException("Usuario não encontrado!");
        return parseUsuario(result);

    }

    public List<Usuario> getAll() throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_PC_USERS");
        ResultSet result = stm.executeQuery();
        List<Usuario> listausuarios = new ArrayList<>();
        while (result.next()) {
           listausuarios.add(parseUsuario(result));
        }
        return listausuarios;
    }

    public void excluir(String cpf) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("DELETE FROM T_PC_USERS WHERE cpf_user = ?");
        stm.setString(1, cpf);
        int linhasAfetadas = stm.executeUpdate();
        if(linhasAfetadas == 0)
            throw new EntidadeNaoEncontradaException("Usuario não encontrado!");

    }

    public void atualizarUsuario(Usuario usuario) throws  SQLException {
        PreparedStatement stm = conexao.prepareStatement("UPDATE T_PC_USERS SET nm_user = ?, email_user = ?, phone_user = ?, password_user = ? WHERE cpf_user = ?");
        stm.setString(1, usuario.getNmUsuario());
        stm.setString(2, usuario.getEmailUsuario());
        stm.setString(3, usuario.getCelularUsuario());
        stm.setString(4, usuario.getSenhaUsuario());
        stm.setString(5, usuario.getCpfUsuario());
        stm.executeUpdate();

        int linhasAfetadas = stm.executeUpdate();
        System.out.println("Linhas alteradas no banco: " + linhasAfetadas);

    }
}

