package com.offerApi.offer.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import lombok.Data;

/**
 *
 * @author enzo
 */

@Entity
@Table(name = "offers_new") // 👉 Cambiado para usar la tabla correcta
@Data
public class Offer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotBlank
    @Column(name = "name", nullable = false)
    private String name;

    @NotBlank
    @Column(name = "image", nullable = false)
    private String image;


    @NotBlank
    @Column(name = "stock", nullable = false)
    private String stock;

    @NotNull
    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "discount")
    private Integer discount;

    @Column(name = "installments")
    private String installments;

    @Column(name = "shipping")
    private String shipping;

    @NotBlank
    @Size(max = 1000)
    @Column(name = "description", nullable = false, length = 1000)
    private String description;

    @NotBlank
    @Column(name = "category", nullable = false)
    private String category;

    @NotNull
    @Column(name = "category_id", nullable = false)
    private Integer categoryId;

    @NotBlank
    @Column(name = "`condition`", nullable = false) 
    private String condition;

    @NotBlank
    @Column(name = "seller", nullable = false)
    private String seller;

    @NotBlank
    @Column(name = "location", nullable = false)
    private String location;

    @NotNull
    @Column(name = "is_owner", nullable = false)
    private Boolean isOwner;
    
    public Offer() {
        this.stock = "Only 2 left in stock";
        this.seller = "Fashion Store\"";
        this.isOwner = true;
        this.installments = "Or 6 installments of $5.00";
        this.shipping = "Free Shipping";
    }
    
}
