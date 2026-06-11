package com.digitalpaper.core.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.digitalpaper.core.entity.Document;


public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByProcessIdAndExpiredAtIsNull(Long processId);

}
