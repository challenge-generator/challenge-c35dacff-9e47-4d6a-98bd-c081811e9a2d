package application.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
    @NotBlank(message = "El nombre del producto no puede estar vacío")
    String name,

    @NotNull(message = "El precio del producto no puede ser nulo")
    @Positive(message = "El precio debe ser positivo")
    BigDecimal price,

    @NotNull(message = "El stock no puede ser nulo")
    @Min(value = 0, message = "El stock no puede ser negativo")
    Integer stock,

    @NotBlank(message = "La categoría no puede estar vacía")
    String category
) {
}