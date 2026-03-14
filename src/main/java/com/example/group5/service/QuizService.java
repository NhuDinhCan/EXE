package com.example.group5.service;

import com.example.group5.dto.AnswerDTO;
import com.example.group5.dto.CareerResultDTO;
import com.example.group5.entity.Career;
import com.example.group5.entity.QuestionCareerWeight;
import com.example.group5.repositpry.CareerRepository;
import com.example.group5.repositpry.QuestionCareerWeightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuestionCareerWeightRepository weightRepository;
    private final CareerRepository careerRepository;

    public List<CareerResultDTO> calculateResult(List<AnswerDTO> answers){

        Map<Long,Integer> answerMap = answers.stream()
                .collect(Collectors.toMap(
                        AnswerDTO::getQuestionId,
                        AnswerDTO::getScore
                ));

        List<Long> questionIds = answers.stream()
                .map(AnswerDTO::getQuestionId)
                .toList();

        List<QuestionCareerWeight> weights =
                weightRepository.findByQuestionIdIn(questionIds);

        Map<Long,Double> careerScore = new HashMap<>();

        for (QuestionCareerWeight w : weights){

            Integer userScore = answerMap.get(w.getQuestion().getId());

            double score = userScore * w.getWeight();

            Long careerId = w.getCareer().getId();

            careerScore.put(
                    careerId,
                    careerScore.getOrDefault(careerId,0.0) + score
            );
        }

        return careerScore.entrySet()
                .stream()
                .sorted((a,b)->Double.compare(b.getValue(),a.getValue()))
                .map(e -> {
                    Career career = careerRepository.findById(e.getKey()).orElse(null);

                    return CareerResultDTO.builder()
                            .careerId(e.getKey())
                            .score(e.getValue())
                            .careerName(career.getName())
                            .build();
                })
                .toList();
    }
}