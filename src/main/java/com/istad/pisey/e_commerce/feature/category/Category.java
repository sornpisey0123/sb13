package com.istad.pisey.e_commerce.feature.category;

import com.istad.pisey.e_commerce.feature.product.Product;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // IDENTITY auto increment
    private Integer id;

    @Column(unique = true, nullable = false, length = 50)
    private String name;

    private String icon;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Boolean isDeleted;

    @ManyToOne
    @JoinColumn(name = "parent_category_id") // self join.
    private Category parentCategory;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

}
