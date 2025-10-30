package com.du.lostbelongs.controller;

import com.du.lostbelongs.entity.LostItem;
import com.du.lostbelongs.entity.Image;
import com.du.lostbelongs.repository.ImageRepository;
import com.du.lostbelongs.repository.LostItemRepository;
import com.du.lostbelongs.service.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/lostitems")
@RequiredArgsConstructor
public class LostItemController {

    private final LostItemRepository lostItemRepository;
    private final ImageRepository imageRepository;

    @Value("${upload.path}")
    private String uploadPath;  // application.properties에서 upload.path를 읽어옵니다.

    // 분실물 등록 폼
    @GetMapping("/new")
    public String createLostItemForm(Model model) {
        model.addAttribute("lostItem", new LostItem());
        return "lostitem_form";
    }

    // 분실물 등록 처리
    @PostMapping("/save")
    public String saveLostItem(@ModelAttribute LostItem lostItem,
                               @RequestParam("files") MultipartFile[] files) throws IOException {

        List<Image> uploadedImages = new ArrayList<>();

        // 이미지 파일 처리
        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String originalFilename = file.getOriginalFilename();
                String uuid = UUID.randomUUID().toString();
                String newFilename = uuid + "_" + originalFilename;

                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdirs();

                File destFile = new File(uploadDir, newFilename);
                file.transferTo(destFile);

                Image image = new Image();
                image.setFileName(originalFilename);
                image.setFilePath("/uploads/" + newFilename);
                image.setLostItem(lostItem);  // 관계 설정

                uploadedImages.add(image);
            }
        }

        lostItem.setImages(uploadedImages);
        lostItemRepository.save(lostItem);  // cascade로 이미지도 함께 저장됨


        return "redirect:/lostitems/list";  // 목록 페이지로 리다이렉트
    }


    // 분실물 목록 조회
    @GetMapping("/list")
    public String listLostItems(Model model) {
        List<LostItem> lostItems = lostItemRepository.findByCompleted(false);
        model.addAttribute("lostItems", lostItems);
        return "lostitem_list";
    }

    @GetMapping("/completed")
    public String completedList(Model model) {
        List<LostItem> completedItems = lostItemRepository.findByCompleted(true);
        model.addAttribute("lostItems", completedItems);
        return "lostitem_completed";
    }

    @PostMapping("/complete/{id}")
    public String completeLostItem(@PathVariable Long id) {
        LostItem item = lostItemRepository.findById(id).orElseThrow();
        item.setCompleted(true); // 완료로 변경
        lostItemRepository.save(item);
        return "redirect:/lostitems/list";
    }

    @PostMapping("/delete/{id}")
    public String deleteLostItem(@PathVariable Long id) {
        lostItemRepository.deleteById(id);
        return "redirect:/lostitems/completed";
    }

//    @GetMapping("/stats")
//    public String showStats(Model model) {
//        long totalCount = lostItemRepository.count();
//        long completedCount = lostItemRepository.countByStatus("완료");
//        long processingCount = totalCount - completedCount;
//
//        model.addAttribute("totalCount", totalCount);
//        model.addAttribute("completedCount", completedCount);
//        model.addAttribute("processingCount", processingCount);
//
//        // 월별 데이터
//        model.addAttribute("monthLabels", List.of("1월","2월","3월","4월","5월"));
//        model.addAttribute("monthlyLostCounts", List.of(5,10,7,14,9));
//        model.addAttribute("monthlyCompletedCounts", List.of(2,6,3,8,5));
//
//        return "lostitem_stats";
//    }
}
