package com.appdev.geeks.daclang5.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.appdev.geeks.daclang5.entity.SectionEntity;
import com.appdev.geeks.daclang5.repository.SectionRepository;

@Service
public class SectionService {

    private final SectionRepository sectionRepository;

    public SectionService(SectionRepository sectionRepository) {
        this.sectionRepository = sectionRepository;
    }

    public SectionEntity saveSection(SectionEntity section) {
        return sectionRepository.save(section);
    }

    public List<SectionEntity> getAllSections() {
        return sectionRepository.findAll();
    }

    public Optional<SectionEntity> getSectionById(Long id) {
        return sectionRepository.findById(id);
    }

    public SectionEntity updateSection(Long id, SectionEntity updatedSection) {
        return sectionRepository.findById(id).map(section -> {
            section.setSectionName(updatedSection.getSectionName());
            section.setSectionLevel(updatedSection.getSectionLevel());
            section.setSectionYear(updatedSection.getSectionYear());
            return sectionRepository.save(section);
        }).orElseThrow(() -> new RuntimeException("Section not found with id " + id));
    }

    public void deleteSection(Long id) {
        sectionRepository.deleteById(id);
    }
}
