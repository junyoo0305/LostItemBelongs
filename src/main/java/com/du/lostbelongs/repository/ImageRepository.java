package com.du.lostbelongs.repository;

import com.du.lostbelongs.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImageRepository extends JpaRepository<Image,Long> {
    List<Image> findBylostItemId(Long lostItemId);
}
