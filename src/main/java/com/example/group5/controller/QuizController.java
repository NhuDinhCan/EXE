package com.example.group5.controller;

import com.example.group5.dto.AnswerDTO;
import com.example.group5.dto.CareerResultDTO;
import com.example.group5.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @PostMapping("/result")
    public List<CareerResultDTO> calculateResult(@RequestBody List<AnswerDTO> answers){
        return quizService.calculateResult(answers);
    }
}