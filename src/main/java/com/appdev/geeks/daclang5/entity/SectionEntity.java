package com.appdev.geeks.daclang5.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sections")
public class SectionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sectionId;

    private String sectionName;
    private String sectionLevel;
    private String sectionYear;

    public SectionEntity() {}

    public SectionEntity(String sectionName, String sectionLevel, String sectionYear) {
        this.sectionName = sectionName;
        this.sectionLevel = sectionLevel;
        this.sectionYear = sectionYear;
    }

    public Long getSectionId() { return sectionId; }
    public void setSectionId(Long sectionId) { this.sectionId = sectionId; }

    public String getSectionName() { return sectionName; }
    public void setSectionName(String sectionName) { this.sectionName = sectionName; }

    public String getSectionLevel() { return sectionLevel; }
    public void setSectionLevel(String sectionLevel) { this.sectionLevel = sectionLevel; }

    public String getSectionYear() { return sectionYear; }
    public void setSectionYear(String sectionYear) { this.sectionYear = sectionYear; }
}
