package com.example.group5.controller;

import com.example.group5.dto.UniversityRequestDTO;
import com.example.group5.dto.UniversityResponseDTO;
import com.example.group5.service.UniversityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/university")
@RequiredArgsConstructor
public class UniversityController {

    private final UniversityService universityService;

    @PostMapping("/suggest")
    public List<UniversityResponseDTO> suggestUniversity(
            @RequestBody UniversityRequestDTO request
    ){
        return universityService.suggestUniversity(request);
    }
}