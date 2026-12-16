import Password.PasswordCriptograf;
import Usuarios.Usuarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateMain {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/ebac-avaliacao?useSSL=false&serverTimeZone=UTC";
        String usuario = "root";
        String senha = PasswordCriptograf.getPassword();

        try {

            Usuarios usuariosAtualizarEmail = new Usuarios("Jose Padrinho Santos", "jose.padrinhoNOVO@outlook.com");

            Connection conexao = DriverManager.getConnection(url, usuario, senha);

            System.out.println("Conexão ao banco de dados bem-sucedida");

            String sqlUpdate = "UPDATE usuarios SET email = ? WHERE nome = ?";

            PreparedStatement statement = conexao.prepareStatement(sqlUpdate);

            statement.setString(1, usuariosAtualizarEmail.getEmail());
            statement.setString(2, usuariosAtualizarEmail.getNome());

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