package com.du.lostbelongs.service;

import com.du.lostbelongs.entity.LostItem;
import com.du.lostbelongs.repository.LostItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LostItemService {

    private final LostItemRepository lostItemRepository;

    public Map<String, Long> getMonthlyStats() {
        List<LostItem> allItems = lostItemRepository.findAll();

        // 월별 등록 건수
        Map<String, Long> monthlyCount = allItems.stream()
                .filter(item -> item.getLostDate() != null)
                .collect(Collectors.groupingBy(
                        item -> item.getLostDate().getMonth().toString(), Collectors.counting()
                ));

        // 월 순서 정렬 (JAN, FEB → ...)
        return Arrays.stream(Month.values())
                .map(Month::toString)
                .filter(monthlyCount::containsKey)
                .collect(Collectors.toMap(
                        m -> m, monthlyCount::get, (a, b) -> a, LinkedHashMap::new
                ));
    }

    public long getTotalCount() {
        return lostItemRepository.count();
    }

    public long getCompletedCount() {
        return lostItemRepository.findByCompleted(true).size();
    }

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
