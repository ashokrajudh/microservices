package com.aaslin.question_service.services;


import com.aaslin.question_service.models.Question;
import com.aaslin.question_service.models.QuestionWrapper;
import com.aaslin.question_service.models.Response;
import com.aaslin.question_service.repositories.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    QuestionRepository questionRepository;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionRepository.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(questionRepository.findAll(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionRepository.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(questionRepository.findByCategory(category), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionRepository.save(question);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);

    }

    public ResponseEntity<String> deleteQuestionById(int id) {
        questionRepository.deleteById(id);
        return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer numberOfQuestions) {

        return new ResponseEntity<>(questionRepository.findRandomQuestionsByCategory(category, numberOfQuestions),
                HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsByIds(List<Integer> questionIds) {

        List<QuestionWrapper> questionWrappers = new ArrayList<>();
        List<Optional<Question>> questions = new ArrayList<>();
        for (Integer id : questionIds) {
            questions.add(questionRepository.findById(id));
        }

        for (Optional<Question> question : questions) {
            QuestionWrapper questionWrapper = new QuestionWrapper();
            questionWrapper.setId(question.get().getId());
            questionWrapper.setQuestionTitle(question.get().getQuestionTitle());
            questionWrapper.setOption1(question.get().getOption1());
            questionWrapper.setOption2(question.get().getOption2());
            questionWrapper.setOption3(question.get().getOption3());
            questionWrapper.setOption4(question.get().getOption4());
            questionWrappers.add(questionWrapper);
        }


        return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {

        int right = 0;
        for (Response response : responses) {
            Optional<Question> question = questionRepository.findById(response.getId());
            if (question.get().getRightAnswer().equals(response.getResponse())) {
                right++;
            }
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
