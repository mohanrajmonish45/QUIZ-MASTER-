package entity;

public class Result {

    private int id;
    private String username;
    private int score;
    private int total;
    private String status;

    public Result() {}

    public Result(String username, int score, int total, String status) {
        this.username = username;
        this.score = score;
        this.total = total;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}