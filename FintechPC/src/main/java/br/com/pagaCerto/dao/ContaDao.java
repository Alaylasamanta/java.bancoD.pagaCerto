package br.com.pagaCerto.dao;
import br.com.pagaCerto.dao.BoletoDao;
import br.com.pagaCerto.exception.EntidadeNaoEncontradaException;
import br.com.pagaCerto.model.Boleto;
import br.com.pagaCerto.model.ContaPC;
import br.com.pagaCerto.model.Usuario;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import br.com.pagaCerto.factory.ConnectionFactory;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.Date;


public class ContaDao {
    private Connection conexao;
    public ContaDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    private ContaPC parseContaPC(ResultSet result) throws SQLException {
        int codigo = result.getInt("id_account_pc");
        String cpf = result.getString("cpf_user");
        String nome = result.getString("nm_user");
        String numeroConta = result.getString("account_pc");
        String numeroAgencia = result.getString("branch_number");
        String tipoConta = result.getString("type_account");
        String saldoConta = result.getString("value_account");

        return new ContaPC(codigo,cpf,nome,numeroConta,numeroAgencia,tipoConta,saldoConta);
    }

    public void cadastrar(ContaPC conta) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("INSERT INTO T_PC_ACCOUNT (id_account_pc,account_pc,branch_number,type_account,value_account) VALUES (seq_account_pc.nextval,?,?,?,?)");
        stm.setString(1, conta.getNumeroConta());
        stm.setString(2, conta.getNumeroAgencia());
        stm.setString(3, conta.getTipoConta());
        stm.setString(4, conta.getSaldoConta());
        stm.executeUpdate();
    }

    public void fecharConexao() throws SQLException {
        conexao.close();
    }

    public ContaPC buscarContaPorCodigo(int codigo) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm= conexao.prepareStatement("SELECT * FROM T_PC_ACCOUNT WHERE id_account_pc=?");
        stm.setInt(1, codigo);
        ResultSet result = stm.executeQuery();
        if(!result.next())
            throw new EntidadeNaoEncontradaException("Conta não localizada");
        return parseContaPC(result);
    }

    public List<ContaPC> getAll() throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_PC_ACCOUNT");
        ResultSet result = stm.executeQuery();
        List<ContaPC> listaContas = new ArrayList<>();
        while (result.next()) {
            listaContas.add(parseContaPC(result));
        }
        return listaContas;
    }


    public void ExcluirContaPC(int codigo) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("DELETE FROM T_PC_ACCOUNT WHERE id_account_pc=?");
        stm.setInt(1, codigo);
        int linhasAfetadas = stm.executeUpdate();
        if (linhasAfetadas == 0) {
            throw new EntidadeNaoEncontradaException("Conta não encontrada");
        }
    }


    public void atualizarContaPC(ContaPC conta) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("UPDATE T_PC_ACCOUNT SET account_pc = ?, branch_number = ?, type_account = ? WHERE id_account_pc=?");
        stm.setString(1, conta.getNumeroConta());
        stm.setString(2, conta.getNumeroAgencia());
        stm.setString(3, conta.getTipoConta());
        stm.setInt(4, conta.getCodigo());
        stm.executeUpdate();

        int linhasAfetadas = stm.executeUpdate();
        System.out.println(linhasAfetadas + "Linhas afetadas no banco de dados ");
    }
}
