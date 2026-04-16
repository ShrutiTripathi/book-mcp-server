package com.shruti.repository;

import com.shruti.entity.BookDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookDetailRepository extends JpaRepository<BookDetail, Integer> {

    @Query("SELECT bd FROM BookDetail bd WHERE UPPER(bd.difficulty) = UPPER(:difficulty)")
    List<BookDetail> findByDifficultyIgnoreCase(@Param("difficulty") String difficulty);

    @Query("SELECT bd FROM BookDetail bd WHERE LOWER(bd.topics) LIKE LOWER(CONCAT('%', :topic, '%'))")
    List<BookDetail> findByTopicContaining(@Param("topic") String topic);

    @Query("SELECT bd FROM BookDetail bd WHERE LOWER(bd.targetAudience) LIKE LOWER(CONCAT('%', :audience, '%'))")
    List<BookDetail> findByTargetAudience(@Param("audience") String audience);

    @Query("SELECT bd FROM BookDetail bd WHERE bd.awards IS NOT NULL AND bd.awards <> 'None'")
    List<BookDetail> findAwardWinningBooks();

    @Query("SELECT DISTINCT bd.difficulty FROM BookDetail bd ORDER BY bd.difficulty")
    List<String> findDistinctDifficulties();
}
