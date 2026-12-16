import Password.PasswordCriptograf;
import java.sql.*;

public class ConsultaMain {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/ebac-avaliacao?useSSL=false&serverTimeZone=UTC";
        String usuario = "root";
        String senha = PasswordCriptograf.getPassword();

        try {
            String sqlConsult = "SELECT id_usuario, nome, email FROM usuarios";
            Connection conexao = DriverManager.getConnection(url, usuario, senha);
            PreparedStatement statement = conexao.prepareStatement(sqlConsult);
            ResultSet result = statement.executeQuery();

            System.out.println("Conexão ao banco de dados bem-sucedida");

            boolean registroEncontrado = false;

            while (result.next()) {
                registroEncontrado = true;
                int id = result.getInt("id_usuario");
                String nome = result.getString("nome");
                String email = result.getString("email");

                System.out.println("ID: "+id+ "- Nome: "+nome+ "- Email: "+email);

            }

            if (!registroEncontrado)
                System.out.println("Nenhum registro encontrado em seu banco de dados");

            conexao.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao conectar ao banco de dados" + e.getMessage());
        }
    }
}
