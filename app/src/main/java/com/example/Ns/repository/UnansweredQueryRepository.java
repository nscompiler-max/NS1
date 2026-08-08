package com.example.Ns.repository;

import com.example.Ns.entity.UnansweredQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnansweredQueryRepository extends JpaRepository<UnansweredQuery, Long> {
    List<UnansweredQuery> findAllByResolvedFalse();
}
