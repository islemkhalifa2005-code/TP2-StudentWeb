package om.studentweb;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<String[]> students = new ArrayList<>();
        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = ""; 

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
           
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                String[] s = new String[4];
                s[0] = String.valueOf(rs.getInt("id"));
                s[1] = rs.getString("name");
                s[2] = rs.getString("section");
                s[3] = String.valueOf(rs.getDouble("grade"));
                students.add(s);
            }
            conn.close();
        } catch (Exception e) {
            
            e.printStackTrace();
        }

       
        request.setAttribute("studentsList", students);
      
        request.getRequestDispatcher("/students.jsp").forward(request, response);
    }
}