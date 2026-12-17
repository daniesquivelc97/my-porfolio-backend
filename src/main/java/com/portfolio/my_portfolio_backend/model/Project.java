package com.portfolio.my_portfolio_backend.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project {
    private Long id;
    @NotBlank(message = "El título no puede estar vacío")
    private String title;
    @NotBlank(message = "La descripción no puede estar vacía")
    private String description;
    @NotBlank(message = "La imagen no puede estar vacía")
    private String imageUrl;
    @NotBlank(message = "La URL del proyecto no puede estar vacía")
    private String projectUrl;
    private Long personalInfoId; // Clave foránea a PersonalInfo
}
