package com.researchhub.service;

import com.researchhub.model.*; import com.researchhub.repository.PaperRepository;
import org.springframework.stereotype.Service; import org.springframework.web.multipart.MultipartFile;
import java.io.IOException; import java.nio.file.*; import java.util.*;

@Service public class PaperService {
 private final PaperRepository papers; private final Path uploadRoot=Paths.get("uploads").toAbsolutePath().normalize();
 public PaperService(PaperRepository papers){this.papers=papers;}
 public List<ResearchPaper> list(Long owner,String q){return q==null||q.isBlank()?papers.findByOwnerIdOrderByUploadedAtDesc(owner):papers.searchOwned(owner,q.trim());}
 public ResearchPaper upload(AppUser owner,String title,String authors,Integer year,String subject,String keywords,String description,MultipartFile file) throws IOException {
  if(file==null||file.isEmpty()) throw new IllegalArgumentException("Please select a PDF file.");
  String original=Objects.requireNonNullElse(file.getOriginalFilename(),"paper.pdf");
  if(!original.toLowerCase().endsWith(".pdf") || (file.getContentType()!=null && !file.getContentType().equalsIgnoreCase("application/pdf"))) throw new IllegalArgumentException("Only PDF files are allowed.");
  Files.createDirectories(uploadRoot); String stored=UUID.randomUUID()+".pdf"; Path target=uploadRoot.resolve(stored).normalize();
  if(!target.startsWith(uploadRoot)) throw new IllegalArgumentException("Invalid file name."); file.transferTo(target);
  ResearchPaper p=new ResearchPaper();p.setTitle(title.trim());p.setAuthors(authors.trim());p.setPublicationYear(year);p.setSubject(subject);p.setKeywords(keywords);p.setDescription(description);p.setFilePath(target.toString());p.setOwner(owner);return papers.save(p);
 }
 public ResearchPaper owned(Long id,Long owner){return papers.findById(id).filter(p->p.getOwner().getId().equals(owner)).orElseThrow(()->new NoSuchElementException("Paper not found."));}
 public void delete(Long id,Long owner) throws IOException {ResearchPaper p=owned(id,owner);Files.deleteIfExists(Paths.get(p.getFilePath()));papers.delete(p);}
}
