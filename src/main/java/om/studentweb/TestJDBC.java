
package om.studentweb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class TestJDBC {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = "";

        try {

            Connection con = DriverManager.getConnection(
                url, user, password
            );

            System.out.println("Connexion réussie !");

            // INSERT : Ajouter un étudiant
            String sql = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Ahmed");
            ps.setString(2, "GL");
            ps.setDouble(3, 14.5);

            int lignes = ps.executeUpdate();

            System.out.println("Étudiant ajouté : " + lignes);
            ps.close();

            // UPDATE : Modifier la note
            String sqlUpdate = "UPDATE students SET grade = ? WHERE name = ?";

            PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);

            psUpdate.setDouble(1, 16.0);
            psUpdate.setString(2, "Ahmed");

            int lignesModifiees = psUpdate.executeUpdate();

            System.out.println("Étudiants modifiés : " + lignesModifiees);
            psUpdate.close();

            // DELETE : Supprimer un étudiant
            String sqlDelete = "DELETE FROM students WHERE name = ?";

            PreparedStatement psDelete = con.prepareStatement(sqlDelete);

            psDelete.setString(1, "Ahmed");

            int lignesSupprimees = psDelete.executeUpdate();

            System.out.println("Étudiants supprimés : " + lignesSupprimees);
            psDelete.close();

            // SELECT : Afficher les étudiants
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM students"
            );

            System.out.println("Liste des étudiants :");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("section") + " | " +
                    rs.getDouble("grade")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
