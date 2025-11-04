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

        // 월별 데이터 집계
        Map<Integer, Long> monthlyCount = allItems.stream()
                .filter(item -> item.getLostDate() != null)
                .collect(Collectors.groupingBy(
                        item -> item.getLostDate().getMonthValue(), // 1~12 숫자 월
                        Collectors.counting()
                ));

        // 한글 월 이름으로 변환
        String[] monthNames = {"1월", "2월", "3월", "4월", "5월", "6월", "7월", "8월", "9월", "10월", "11월", "12월"};
        Map<String, Long> result = new LinkedHashMap<>();
        for (int i = 1; i <= 12; i++) {
            result.put(monthNames[i - 1], monthlyCount.getOrDefault(i, 0L));
        }
        return result;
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
