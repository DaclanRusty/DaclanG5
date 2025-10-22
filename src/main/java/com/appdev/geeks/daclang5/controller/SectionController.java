package com.appdev.geeks.daclang5.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.appdev.geeks.daclang5.entity.SectionEntity;
import com.appdev.geeks.daclang5.service.SectionService;

@RestController
@RequestMapping("/api/sections")
public class SectionController {

    private final SectionService sectionService;

    public SectionController(SectionService sectionService) {
        this.sectionService = sectionService;
    }

    // CREATE
    @PostMapping
    public SectionEntity createSection(@RequestBody SectionEntity section) {
        return sectionService.saveSection(section);
    }


    // READ ALL
    @GetMapping
    public List<SectionEntity> getAllSections() {
        return sectionService.getAllSections();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<SectionEntity> getSectionById(@PathVariable Long id) {
        return sectionService.getSectionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public SectionEntity updateSection(@PathVariable Long id, @RequestBody SectionEntity section) {
        return sectionService.updateSection(id, section);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSection(@PathVariable Long id) {
        sectionService.deleteSection(id);
        return ResponseEntity.noContent().build();
    }
}
