import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AlunoDAO {

    public void incluir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO aluno (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexao.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, aluno.nome);
            ps.setInt(2, aluno.idade);
            ps.setFloat(3, aluno.peso);
            ps.setFloat(4, aluno.altura);
            ps.setString(5, aluno.objetivo);
            ps.executeUpdate();
        }
    }
}