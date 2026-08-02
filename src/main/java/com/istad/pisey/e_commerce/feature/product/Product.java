package com.istad.pisey.e_commerce.feature.product;

import com.istad.pisey.e_commerce.feature.tag.Tag;
import com.istad.pisey.e_commerce.feature.category.Category;
import com.istad.pisey.e_commerce.feature.order.OrderLine;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 100, nullable = false)
    private String code;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Boolean isAvailable;

    @Column(nullable = false)
    private Boolean isDelete;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer qty;

    @Column(nullable = false)
    private String slug;

    @Column(nullable = false)
    private String thumbnail;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @ManyToOne
    private Category category;

    @OneToMany(mappedBy = "product")
    private List<OrderLine> orderLines;

    @ManyToMany
    @JoinTable(
            name = "products_tags_data", // change table's name
            joinColumns = @JoinColumn(name = "product_id"), // change product FK
            inverseJoinColumns = @JoinColumn(name = "tag_id") // change tag FK
    )
    private List<Tag> tags;

}
