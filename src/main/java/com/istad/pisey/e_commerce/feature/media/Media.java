package com.istad.pisey.e_commerce.feature.media;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "medias")
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, length = 10)
    private String extension;

    private Long size;

    @Column(nullable = false, length = 32)
    private String mediaType;

//    @Column(nullable = false)
//    private String mime;

    private Boolean isDraft;
}
