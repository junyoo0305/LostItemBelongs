package com.du.lostbelongs.service;

import com.du.lostbelongs.entity.LostItem;
import com.du.lostbelongs.repository.LostItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LostItemService {

    private final LostItemRepository lostItemRepository;

    public List<LostItem> findAll(){
        return lostItemRepository.findAll();
    }

    public Optional<LostItem> findByItemId(Long id){
        return lostItemRepository.findById(id);
    }

    public LostItem save(LostItem lostItem){
        return lostItemRepository.save(lostItem);
    }

    public void deleteByItemId(Long id){
        lostItemRepository.deleteById(id);
    }

}
