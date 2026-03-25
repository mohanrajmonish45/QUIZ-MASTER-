package service;

import repository.QuestionRepository;
import entity.Question;

public class QuestionService {

    QuestionRepository repo = new QuestionRepository();

    public void add(Question q) { repo.addQuestion(q); }
    public void view() { repo.viewQuestions(); }
    public void update(Question q) { repo.updateQuestion(q); }
    public void delete(int id) { repo.deleteQuestion(id); }
}