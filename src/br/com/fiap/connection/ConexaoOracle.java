package br.com.fiap.connection;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoOracle {
    private static final String URL = "jdbc:oracle:thin:@ORACLE.FIAP.COM.BR:1521:ORCL";
    private static final String USUARIO = "rm560272";
    private static final String SENHA = "fiap26";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
