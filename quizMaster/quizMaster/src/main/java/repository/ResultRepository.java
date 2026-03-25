package repository;

import util.DBConnection;
import entity.Result;
import java.sql.*;

public class ResultRepository {

    public void saveResult(Result r) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO result(username, score, total, status) VALUES(?,?,?,?)");

            ps.setString(1, r.getUsername());
            ps.setInt(2, r.getScore());
            ps.setInt(3, r.getTotal());
            ps.setString(4, r.getStatus());

            ps.executeUpdate();
            System.out.println("Result Saved");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewResults() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM result");

            while (rs.next()) {
                System.out.println(
                        rs.getString("username") + " Score: " +
                        rs.getInt("score") + "/" +
                        rs.getInt("total") + " " +
                        rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}