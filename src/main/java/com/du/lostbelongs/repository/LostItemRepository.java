package com.du.lostbelongs.repository;

import com.du.lostbelongs.entity.LostItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LostItemRepository extends JpaRepository<LostItem, Long> {
    List<LostItem> findByCompleted(boolean completed);

    long countByCompletedTrue();

    long countByCompletedFalse();

}
