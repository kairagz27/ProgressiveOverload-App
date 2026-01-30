package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exercises") // Адрес, по которому будет доступен API
public class ExerciseController {

    @Autowired
    private ExerciseRepository repository;

    // Этот метод сработает, когда ты откроешь страницу в браузере
    @GetMapping
    public List<Exercise> getAllExercises() {
        return repository.findAll(); // Вернет все упражнения в формате JSON
    }
}