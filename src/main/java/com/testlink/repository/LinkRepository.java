package com.testlink.repository;


import com.testlink.dto.LinkResponse;
import com.testlink.model.Link;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LinkRepository extends JpaRepository<Link, Long> {
    Optional<Link> findByCode(String code);
    boolean existsByCode(String code);
    void deleteByCode(String code);
}