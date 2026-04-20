package ru.otus.hw.dao;

import lombok.RequiredArgsConstructor;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;
import ru.otus.hw.exceptions.QuestionReadException;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class CsvQuestionDao implements QuestionDao {
    private final String fileName;

    public CsvQuestionDao(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public List<Question> findAll() {
        List<Question> questions = new ArrayList<>();
        // Используем getResourceAsStream, так как файл в ресурсах
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                // Предположим формат: Question;Ans1|true;Ans2|false
                String[] parts = line.split(";");
                String questionText = parts[0];
                List<Answer> answers = new ArrayList<>();
                for (int i = 1; i < parts.length; i++) {
                    String[] ansParts = parts[i].split("\\|");
                    answers.add(new Answer(ansParts[0], Boolean.parseBoolean(ansParts[1])));
                }
                questions.add(new Question(questionText, answers));
            }
        } catch (Exception e) {
            throw new QuestionReadException("Error reading CSV file", e);
        }
        return questions;
    }
}
