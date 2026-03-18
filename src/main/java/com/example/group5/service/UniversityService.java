package com.example.group5.service;

import com.example.group5.dto.UniversityRequestDTO;
import com.example.group5.dto.UniversityResponseDTO;
import com.example.group5.entity.UniversityMajor;
import com.example.group5.repositpry.UniversityMajorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversityService {
    private final UniversityMajorRepository universityMajorRepository;

    public List<UniversityResponseDTO> suggestUniversity(UniversityRequestDTO request) {

        List<UniversityMajor> list =
                universityMajorRepository
                        .findByCareerIdAndScoreRequiredLessThanEqualOrderByScoreRequiredDesc(
                                request.getCareerId(),
                                request.getScore()
                        );

        return list.stream().map(
                u -> UniversityResponseDTO.builder()
                        .universityName(u.getUniversity().getName())
                        .careerName(u.getCareer().getName())
                        .scoreRequired(u.getScoreRequired())

                        .region(u.getUniversity().getRegion())
                        .type(u.getUniversity().getType())
                        .tuitionFee(u.getUniversity().getTuitionFee())

                        .build()
        ).toList();
    }
}
