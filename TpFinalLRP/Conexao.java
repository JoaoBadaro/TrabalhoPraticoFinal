import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    private static final String URL = "jdbc:sqlite:academia.db";

    public static Connection abrir() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver SQLite nao encontrado. Coloque sqlite-jdbc.jar na pasta lib.", e);
        }

        Connection con = DriverManager.getConnection(URL);
        try (Statement st = con.createStatement()) {
            st.execute(
                "CREATE TABLE IF NOT EXISTS aluno ("
              + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
              + "nome TEXT,"
              + "idade INTEGER,"
              + "peso REAL,"
              + "altura REAL,"
              + "objetivo TEXT)"
            );
        }
        return con;
    }
}