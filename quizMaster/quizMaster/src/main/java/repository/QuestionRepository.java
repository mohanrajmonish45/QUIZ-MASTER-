package repository;

import util.DBConnection;
import entity.Question;
import java.sql.*;

public class QuestionRepository {

    public void addQuestion(Question q) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO question(question, option1, option2, option3, option4, correct_answer) VALUES(?,?,?,?,?,?)");

            ps.setString(1, q.getQuestion());
            ps.setString(2, q.getOpt1());
            ps.setString(3, q.getOpt2());
            ps.setString(4, q.getOpt3());
            ps.setString(5, q.getOpt4());
            ps.setInt(6, q.getCorrectAnswer());

            ps.executeUpdate();
            System.out.println("Question Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewQuestions() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM question");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " + rs.getString("question"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateQuestion(Question q) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE question SET question=?, option1=?, option2=?, option3=?, option4=?, correct_answer=? WHERE id=?");

            ps.setString(1, q.getQuestion());
            ps.setString(2, q.getOpt1());
            ps.setString(3, q.getOpt2());
            ps.setString(4, q.getOpt3());
            ps.setString(5, q.getOpt4());
            ps.setInt(6, q.getCorrectAnswer());
            ps.setInt(7, q.getId());

            System.out.println(ps.executeUpdate() > 0 ? "Updated" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteQuestion(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM question WHERE id=?");

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() > 0 ? "Deleted" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}