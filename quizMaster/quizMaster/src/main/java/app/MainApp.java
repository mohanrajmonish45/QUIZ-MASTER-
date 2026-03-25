package app;

import service.*;
import entity.*;
import repository.ResultRepository;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        QuestionService qs = new QuestionService();
        QuizService quiz = new QuizService();
        ResultRepository rr = new ResultRepository();

        while (true) {

            System.out.println("\n1.Add Question\n2.View Questions\n3.Update Question\n4.Delete Question");
            System.out.println("5.Start Quiz\n6.View Results\n7.Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    sc.nextLine();
                    System.out.print("Question: ");
                    String q = sc.nextLine();

                    System.out.print("Opt1: "); String o1 = sc.nextLine();
                    System.out.print("Opt2: "); String o2 = sc.nextLine();
                    System.out.print("Opt3: "); String o3 = sc.nextLine();
                    System.out.print("Opt4: "); String o4 = sc.nextLine();

                    System.out.print("Correct (1-4): ");
                    int ans = sc.nextInt();

                    qs.add(new Question(q, o1, o2, o3, o4, ans));
                    break;

                case 2:
                    qs.view();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Question: ");
                    String nq = sc.nextLine();

                    System.out.print("Opt1: "); String no1 = sc.nextLine();
                    System.out.print("Opt2: "); String no2 = sc.nextLine();
                    System.out.print("Opt3: "); String no3 = sc.nextLine();
                    System.out.print("Opt4: "); String no4 = sc.nextLine();

                    System.out.print("Correct: ");
                    int nans = sc.nextInt();

                    qs.update(new Question(id, nq, no1, no2, no3, no4, nans));
                    break;

                case 4:
                    System.out.print("ID: ");
                    qs.delete(sc.nextInt());
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Name: ");
                    quiz.startQuiz(sc.nextLine());
                    break;

                case 6:
                    rr.viewResults();
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}