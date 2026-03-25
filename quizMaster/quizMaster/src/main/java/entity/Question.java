package entity;

public class Question {

    private int id;
    private String question;
    private String opt1, opt2, opt3, opt4;
    private int correctAnswer;

    public Question() {}

    public Question(String question, String o1, String o2, String o3, String o4, int ans) {
        this.question = question;
        this.opt1 = o1;
        this.opt2 = o2;
        this.opt3 = o3;
        this.opt4 = o4;
        this.correctAnswer = ans;
    }

    public Question(int id, String question, String o1, String o2, String o3, String o4, int ans) {
        this.id = id;
        this.question = question;
        this.opt1 = o1;
        this.opt2 = o2;
        this.opt3 = o3;
        this.opt4 = o4;
        this.correctAnswer = ans;
    }

    public int getId() { return id; }
    public String getQuestion() { return question; }
    public String getOpt1() { return opt1; }
    public String getOpt2() { return opt2; }
    public String getOpt3() { return opt3; }
    public String getOpt4() { return opt4; }
    public int getCorrectAnswer() { return correctAnswer; }
}