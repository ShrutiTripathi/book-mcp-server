package com.shruti.repository;

import com.shruti.entity.ReadingList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReadingListRepository extends JpaRepository<ReadingList, Long> {

    @Query("SELECT r FROM ReadingList r WHERE UPPER(r.recommendation) = 'MUST READ'")
    List<ReadingList> findMustReadBooks();

    @Query("SELECT r FROM ReadingList r WHERE UPPER(r.recommendation) = 'RECOMMENDED'")
    List<ReadingList> findRecommendedBooks();

    @Query("SELECT r FROM ReadingList r WHERE UPPER(r.recommendation) = 'OPTIONAL'")
    List<ReadingList> findOptionalBooks();

    @Query("SELECT r FROM ReadingList r WHERE UPPER(r.category) = UPPER(:category)")
    List<ReadingList> findByCategoryIgnoreCase(@Param("category") String category);

    @Query("SELECT DISTINCT r.category FROM ReadingList r ORDER BY r.category")
    List<String> findDistinctCategories();

    @Query("SELECT r FROM ReadingList r WHERE UPPER(r.recommendation) IN ('MUST READ', 'RECOMMENDED')")
    List<ReadingList> findSuggestedBooks();
}
