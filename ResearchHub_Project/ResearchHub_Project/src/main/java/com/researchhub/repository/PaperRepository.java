package com.researchhub.repository;
import com.researchhub.model.ResearchPaper; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import java.util.List;
public interface PaperRepository extends JpaRepository<ResearchPaper,Long> {
 List<ResearchPaper> findByOwnerIdOrderByUploadedAtDesc(Long ownerId);
 @Query("select p from ResearchPaper p where p.owner.id=:owner and (lower(p.title) like lower(concat('%',:q,'%')) or lower(p.authors) like lower(concat('%',:q,'%')) or lower(coalesce(p.subject,'')) like lower(concat('%',:q,'%')) or lower(coalesce(p.keywords,'')) like lower(concat('%',:q,'%')) or lower(coalesce(p.description,'')) like lower(concat('%',:q,'%'))) order by p.uploadedAt desc")
 List<ResearchPaper> searchOwned(@Param("owner") Long owner,@Param("q") String query);
}
