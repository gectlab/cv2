import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class CVDisplay extends JFrame {

    JTextArea area;

    public CVDisplay() {

        setTitle("CV Viewer");
        setSize(700, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.PLAIN, 16));
        area.setMargin(new Insets(20,20,20,20));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane pane = new JScrollPane(area);
        add(pane);

        loadCV(1);

        setVisible(true);
    }

    public void loadCV(int userid) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cvdb",
                    "root",
                    "mysql");

            Statement stmt = conn.createStatement();
            StringBuilder cv = new StringBuilder();
            ResultSet rs;

            // USER DETAILS
            rs = stmt.executeQuery("SELECT * FROM user WHERE userid=" + userid);
            while(rs.next()) {

                cv.append("Name: " + rs.getString("firstname") + " " + rs.getString("lastname") + "\n");
                cv.append("Email: " + rs.getString("email") + "\n");
                cv.append("Phone: " + rs.getString("phoneno") + "\n");
                cv.append("Address: " + rs.getString("address") + "\n\n");
            }

            // QUALIFICATION
            rs = stmt.executeQuery("SELECT * FROM qualification WHERE userid=" + userid);
            while(rs.next()) {

                cv.append("Qualification: " + rs.getString("highestqualification") + "\n");
                cv.append("University: " + rs.getString("university") + "\n");
                cv.append("Year: " + rs.getInt("yearofgraduation") + "\n\n");
            }

            // EXPERIENCE
            rs = stmt.executeQuery("SELECT * FROM experience WHERE userid=" + userid);
            while(rs.next()) {

                cv.append("Organization: " + rs.getString("nameoforganization") + "\n");
                cv.append("Designation: " + rs.getString("designation") + "\n\n");
            }

            // SKILLS
            cv.append("Skills:\n");

            rs = stmt.executeQuery("SELECT * FROM skills WHERE userid=" + userid);
            while(rs.next()) {

                cv.append("- " + rs.getString("skills") +
                        " (" + rs.getString("proficiency") + ")\n");
            }

            // PROJECTS
            cv.append("\nProjects:\n");

            rs = stmt.executeQuery("SELECT * FROM projects WHERE userid=" + userid);
            while(rs.next()) {

                cv.append("- " + rs.getString("titles") + "\n");
            }

            area.setText(cv.toString());

            conn.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        new CVDisplay();
    }
                          }
