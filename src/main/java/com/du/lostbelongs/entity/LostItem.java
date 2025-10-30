package com.du.lostbelongs.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LostItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String place;
    private LocalDate lostDate;

    private boolean completed = false;

    @OneToMany(mappedBy = "lostItem", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Image> images = new ArrayList<>();
}
