package com.example.group5.controller;

import com.example.group5.dto.QuestionDTO;
import com.example.group5.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/question")
public class QuestionController {
    private final QuestionService questionService;

    @GetMapping
    public List<QuestionDTO> getAll() {
        return  questionService.getAllQuestions();
    }

}
