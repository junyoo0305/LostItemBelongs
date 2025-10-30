package com.du.lostbelongs;

import com.du.lostbelongs.entity.Image;
import com.du.lostbelongs.entity.LostItem;
import com.du.lostbelongs.repository.LostItemRepository;
import com.du.lostbelongs.repository.ImageRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final LostItemRepository lostItemRepository;
    private final ImageRepository imageRepository;

    public DataInitializer(LostItemRepository lostItemRepository, ImageRepository imageRepository) {
        this.lostItemRepository = lostItemRepository;
        this.imageRepository = imageRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // 데이터가 없으면 샘플 데이터를 추가
        if (lostItemRepository.count() == 0) {
            LostItem lostItem1 = new LostItem();
            lostItem1.setName("에어팟");
            lostItem1.setPlace("학교");
            lostItem1.setLostDate(java.time.LocalDate.of(2025, 10, 4));

            Image image1 = new Image();
            image1.setFileName("에어팟.jpg");
            image1.setFilePath("C:/my-springboot/uploads/에어팟.jpg");

            lostItem1.setImages(Arrays.asList(image1));  // 이미지를 LostItem에 설정

            lostItemRepository.save(lostItem1);  // LostItem 저장 시 Image도 함께 저장됨

            LostItem lostItem2 = new LostItem();
            lostItem2.setName("핸드폰");
            lostItem2.setPlace("카페");
            lostItem2.setLostDate(java.time.LocalDate.of(2025, 9, 30));

            Image image2 = new Image();
            image2.setFileName("에어팟.jpg");
            image2.setFilePath("/uploads/phone.jpg");

            lostItem2.setImages(Arrays.asList(image2));  // 이미지를 LostItem에 설정

            lostItemRepository.save(lostItem2);  // LostItem 저장 시 Image도 함께 저장됨

            System.out.println("샘플 데이터가 삽입되었습니다.");
        }
    }
}
