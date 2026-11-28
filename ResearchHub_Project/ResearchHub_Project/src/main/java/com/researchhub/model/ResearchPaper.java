package com.researchhub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="papers")
public class ResearchPaper {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=300) private String title;
    @Column(nullable=false, length=500) private String authors;
    private Integer publicationYear;
    @Column(length=180) private String subject;
    @Column(length=500) private String keywords;
    @Column(length=3000) private String description;
    @Column(nullable=false, length=700) private String filePath;
    @Column(length=700) private String externalUrl;
    @ManyToOne(optional=false, fetch=FetchType.LAZY) @JoinColumn(name="owner_id") private AppUser owner;
    private LocalDateTime uploadedAt = LocalDateTime.now();
    public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getAuthors(){return authors;} public void setAuthors(String v){authors=v;}
    public Integer getPublicationYear(){return publicationYear;} public void setPublicationYear(Integer v){publicationYear=v;}
    public String getSubject(){return subject;} public void setSubject(String v){subject=v;}
    public String getKeywords(){return keywords;} public void setKeywords(String v){keywords=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getFilePath(){return filePath;} public void setFilePath(String v){filePath=v;}
    public String getExternalUrl(){return externalUrl;} public void setExternalUrl(String v){externalUrl=v;}
    public AppUser getOwner(){return owner;} public void setOwner(AppUser v){owner=v;}
    public LocalDateTime getUploadedAt(){return uploadedAt;}
}
