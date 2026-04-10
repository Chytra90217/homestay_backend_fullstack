package com.example.homestayhub.controller;

import com.example.homestayhub.dto.FrontendMapper;
import com.example.homestayhub.entity.Guide;
import com.example.homestayhub.repository.GuideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guides")
@CrossOrigin(originPatterns = {"http://localhost:*", "https://*.vercel.app"})
@SuppressWarnings({"null", "unchecked"})
public class GuideController {

    @Autowired
    private GuideRepository guideRepository;

    @GetMapping
    public List<FrontendMapper.GuideDto> getAllGuides() {
        return guideRepository.findAll().stream()
                .map(FrontendMapper::toGuideDto)
                .toList();
    }

    @PostMapping
    public Guide createGuide(@RequestBody Guide guide) {
        return guideRepository.save(guide);
    }

    @GetMapping("/{id}")
    public FrontendMapper.GuideDto getGuideById(@PathVariable Long id) {
        return guideRepository.findById(id)
                .map(FrontendMapper::toGuideDto)
                .orElse(null);
    }
}
