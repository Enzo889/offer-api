/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.offerApi.offer.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Data;

/**
 *
 * @author enzo
 */

@Entity
@Table(name = "category")
@Data
public class Category {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_category")
    private Long idCategory;

    @NotBlank
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "id_user_create", nullable = false)
    private Long idUserCreate;
    
 
    @Column(name = "id_user_update", nullable = false)
    private Long idUserUpdate;
    
    @Column(name = "date_create", nullable = false)
    private LocalDateTime dateCreate;
    
    @Column(name = "date_update", nullable = false)
    private LocalDateTime dateUpdate;

    
}
