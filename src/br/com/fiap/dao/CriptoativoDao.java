package br.com.fiap.dao;

import br.com.fiap.model.Criptoativo;
import br.com.fiap.connection.ConexaoOracle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CriptoativoDao {
    private Connection conexao;

    public CriptoativoDao() throws SQLException {
        conexao = ConexaoOracle.conectar();
    }
    //INSERT
    public void inserir(Criptoativo c) throws SQLException{
        String sql = "INSERT INTO TB_CRIPTOATIVO VALUES (?, ?, ?, ?)";

        PreparedStatement stm = conexao.prepareStatement(sql);

        stm.setLong(1, c.getId());
        stm.setString(2, c.getNome());
        stm.setDouble(3, c.getEvolucao());
        stm.setLong(4, c.getId_carteira());


        stm.execute();
        stm.close();
    }

    //UPDATE
    public void atualizar(Criptoativo c) throws SQLException {
        String sql = "UPDATE TB_CRIPTOATIVO SET NOME=?, EVOLUCAO=?, ID_CARTEIRA =? WHERE ID=?";

        PreparedStatement stm = conexao.prepareStatement(sql);

        stm.setString(1, c.getNome());
        stm.setDouble(2, c.getEvolucao());
        stm.setLong(3, c.getId_carteira());
        stm.setLong(4, c.getId());

        stm.execute();
        stm.close();
    }

    //DELETE
    public void excluir(Long id) throws SQLException {
        String sql = "DELETE FROM TB_CRIPTOATIVO WHERE ID=?";

        PreparedStatement stm = conexao.prepareStatement(sql);

        stm.setLong(1, id);

        stm.execute();
        stm.close();
    }

    //SELECT
    public List<Criptoativo> listar() throws SQLException {
        List<Criptoativo> lista = new ArrayList<>();

        String sql = "SELECT * FROM TB_CRIPTOATIVO";

        Statement stm = conexao.createStatement();

        ResultSet result = stm.executeQuery(sql);

        while (result.next()) {

            Criptoativo c = new Criptoativo(
                    result.getLong("ID"),
                    result.getString("NOME"),
                    result.getDouble("EVOLUCAO"),
                    result.getLong("ID_CARTEIRA")
            );
            lista.add(c);
        }
        return lista;
    }
    public void fecharConexao() throws SQLException {
        conexao.close();
    }
}
