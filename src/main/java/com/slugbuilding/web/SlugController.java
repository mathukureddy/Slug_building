package com.slugbuilding.web;

import com.slugbuilding.service.SlugService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/slugs")
public class SlugController {

    private final SlugService slugService;

    public SlugController(SlugService slugService) {
        this.slugService = slugService;
    }

    @PostMapping("/build")
    public ResponseEntity<String> buildSlugs(@RequestParam("file") MultipartFile file) {
        int count = slugService.buildSlugs(file);
        return ResponseEntity.ok("Created " + count + " slugs");
    }
}

