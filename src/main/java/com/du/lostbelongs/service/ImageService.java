package com.du.lostbelongs.service;

import com.du.lostbelongs.entity.Image;
import com.du.lostbelongs.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final ImageRepository imageRepository;

    public Image save(Image image){
        return imageRepository.save(image);
    }

    public void deleteById(Long id){
        imageRepository.deleteById(id);
    }

}
