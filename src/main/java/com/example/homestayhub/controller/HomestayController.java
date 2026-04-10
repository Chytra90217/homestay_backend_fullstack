package com.example.homestayhub.controller;

import com.example.homestayhub.dto.FrontendMapper;
import com.example.homestayhub.entity.Homestay;
import com.example.homestayhub.repository.HomestayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/homestays")
@CrossOrigin(originPatterns = {"http://localhost:*", "https://*.vercel.app"})
@SuppressWarnings({"null", "unchecked"})
public class HomestayController {

    @Autowired
    private HomestayRepository homestayRepository;

    @GetMapping
    public List<FrontendMapper.HomestayDto> getAllHomestays() {
        return homestayRepository.findAll().stream()
                .map(FrontendMapper::toHomestayDto)
                .toList();
    }

    @PostMapping
    public Homestay createHomestay(@RequestBody Homestay homestay) {
        return homestayRepository.save(homestay);
    }

    @GetMapping("/{id}")
    public FrontendMapper.HomestayDto getHomestayById(@PathVariable Long id) {
        return homestayRepository.findById(id)
                .map(FrontendMapper::toHomestayDto)
                .orElse(null);
    }
}
