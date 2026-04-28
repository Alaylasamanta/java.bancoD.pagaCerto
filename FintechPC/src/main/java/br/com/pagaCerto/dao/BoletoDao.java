package br.com.pagaCerto.dao;
import br.com.pagaCerto.exception.EntidadeNaoEncontradaException;
import br.com.pagaCerto.model.Boleto;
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

public class BoletoDao {
    private Connection conexao;
    public BoletoDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    private Boleto parseBoleto(ResultSet result) throws SQLException {
        int codigo = result.getInt("id_outflows");
        Date dataPagamento = result.getDate("date_outflows");
        String descricao = result.getString("description_outflows");
        String valorBoleto = result.getString("value_outflows");
        String tipoBoleto = result.getString("source_outflows");
        return new Boleto(codigo,dataPagamento, descricao, valorBoleto, tipoBoleto);
    }

    public void registrarBoleto(Boleto boleto) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("INSERT INTO T_PC_OUTFLOWS (id_outflows,date_outflows,description_outflows,value_outflows,source_outflows) VALUES (seq_boleto.nextval,?,?,?,?)");
        java.sql.Date dataSql = new java.sql.Date(boleto.getDataPagamento().getTime());
        stm.setDate(1, dataSql);
        stm.setString(2, boleto.getDescrição());
        stm.setString(3, boleto.getValorBoleto());
        stm.setString(4, boleto.getTipoBoleto());
        stm.executeUpdate();
    }

    public void fecharConexao() throws SQLException {
        conexao.close();
    }

    public Boleto buscarBoleto(int codigo) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_PC_OUTFLOWS WHERE id_outflows = ?");
        stm.setInt(1, codigo);
        ResultSet result = stm.executeQuery();
        if (!result.next())
            throw new EntidadeNaoEncontradaException("Boleto não encontrado");
        return parseBoleto(result);
    }

    public List<Boleto> getAll() throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_PC_OUTFLOWS");
        ResultSet result = stm.executeQuery();
        List<Boleto> listaBoletos = new ArrayList<>();
        while (result.next()) {
            listaBoletos.add(parseBoleto(result));
        }
        return listaBoletos;
    }

    public void excluirBoleto(int codigo) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("DELETE FROM T_PC_OUTFLOWS WHERE id_outflows = ?");
        stm.setInt(1, codigo);
        int linhasAfetadas = stm.executeUpdate();
        if (linhasAfetadas == 0) {
            throw new EntidadeNaoEncontradaException("Boleto não encontrado");
        }
    }


    public void atualizarBoleto(Boleto boleto) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("UPDATE T_PC_OUTFLOWS SET date_outflows = ?, description_outflows = ?, value_outflows = ?, type_outflows = ? WHERE id_outflows = ?");
        java.sql.Date dataSql = new java.sql.Date(boleto.getDataPagamento().getTime());
        stm.setInt(1, boleto.getCodigo());
        stm.setDate(2, dataSql);
        stm.setString(3, boleto.getDescrição());
        stm.setString(4, boleto.getValorBoleto());
        stm.setString(5, boleto.getTipoBoleto());
        stm.executeUpdate();

        int linhasAfetadas = stm.executeUpdate();
        System.out.println("Linhas alteradas no banco de dados: " + linhasAfetadas);
    }

}
