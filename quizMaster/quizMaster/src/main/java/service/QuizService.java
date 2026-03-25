package service;

import util.DBConnection;
import repository.ResultRepository;
import entity.Result;

import java.sql.*;
import java.util.Scanner;

public class QuizService {

    public void startQuiz(String username) {

        int score = 0;
        int total = 0;

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM question");

            Scanner sc = new Scanner(System.in);

            while (rs.next()) {

                total++;

                System.out.println("\n" + rs.getString("question"));
                System.out.println("1." + rs.getString("option1"));
                System.out.println("2." + rs.getString("option2"));
                System.out.println("3." + rs.getString("option3"));
                System.out.println("4." + rs.getString("option4"));

                System.out.print("Answer: ");
                int ans = sc.nextInt();

                if (ans == rs.getInt("correct_answer")) {
                    score++;
                }
            }

            String status = (score >= total * 0.5) ? "PASS" : "FAIL";

            ResultRepository rr = new ResultRepository();
            rr.saveResult(new Result(username, score, total, status));

            System.out.println("Score: " + score + "/" + total);
            System.out.println("Status: " + status);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}