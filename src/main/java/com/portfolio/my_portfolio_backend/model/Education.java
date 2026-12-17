package com.portfolio.my_portfolio_backend.model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Education {
    private Long id;
    @NotBlank(message = "El título no puede estar vacío")
    private String degree;
    @NotBlank(message = "La institución no puede estar vacía")
    private String institution;
    @NotNull(message = "La fecha de inicio no puede estar vacía")
    @PastOrPresent(message = "La fecha de inicio no puede ser futura")
    private LocalDate startDate;
    @PastOrPresent(message = "La fecha de fin no puede ser futura")
    private LocalDate endDate;
    @NotBlank(message = "La descripción no puede estar vacía")
    private String description;
    private Long personalInfoId; // Clave foránea a PersonalInfo
}
