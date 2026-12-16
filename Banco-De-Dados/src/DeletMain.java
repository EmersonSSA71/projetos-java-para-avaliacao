import Password.PasswordCriptograf;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeletMain {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/ebac-avaliacao?useSSL=false&serverTimeZone=UTC";
        String usuario = "root";
        String senha = PasswordCriptograf.getPassword();

        try {

            String nomeUsuarioBancoDeDados = "Jose Padrinho Santos";

            Connection conexao = DriverManager.getConnection(url, usuario, senha);

            System.out.println("Conexão ao banco de dados bem-sucedida");

            String sqlDelet = "DELETE FROM usuarios WHERE nome = ?";

            PreparedStatement statement = conexao.prepareStatement(sqlDelet);

            statement.setString(1, nomeUsuarioBancoDeDados);

            int linhasAfetadas = statement.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Comando executado com sucesso!");
            } else {
                System.out.println("Comando não executado!");
            }

            conexao.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao conectar ao banco de dados" + e.getMessage());
        }
    }
}