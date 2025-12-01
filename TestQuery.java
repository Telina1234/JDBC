import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestQuery {
    public static void main(String[] args) {
        
        String url = "jdbc:postgresql://localhost:5432/ma_base"; 
        String user = "mon_utilisateur";
        String password = "mon_mot_de_passe";

        try {
            
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connexion réussie à PostgreSQL !");

            
            Statement stmt = conn.createStatement();

            
            String sql = "SELECT id, nom FROM employes";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                System.out.println(id + " - " + nom);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
        }
    }
}