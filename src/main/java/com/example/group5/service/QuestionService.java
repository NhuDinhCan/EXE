package com.example.group5.service;

import com.example.group5.dto.QuestionDTO;
import com.example.group5.repositpry.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;

    public List<QuestionDTO> getAllQuestions(){
        return questionRepository.findAll()
                .stream()
                .map(q -> QuestionDTO.builder()
                        .id(q.getId())
                        .content(q.getContent())
                        .build())
                .toList();
    }

}
