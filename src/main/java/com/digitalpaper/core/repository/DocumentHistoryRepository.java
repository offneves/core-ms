package com.digitalpaper.core.repository;

import com.digitalpaper.core.entity.DocumentHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DocumentHistoryRepository extends JpaRepository<DocumentHistory, Long> {

    Page<DocumentHistory> findByDocumentIdOrderByVersionNumberDesc(Long documentId, Pageable pageable);

}
