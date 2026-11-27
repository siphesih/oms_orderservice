package fnb.oms_orderservice.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

// Used to create an item and to replace an existing item's details (including restocking).
// Limits match the column definitions on InventoryItem.
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InventoryItemRequest {

    @NotBlank(message = "itemName is required")
    @Size(max = 150, message = "itemName must be at most 150 characters")
    private String itemName;

    @Size(max = 500, message = "description must be at most 500 characters")
    private String description;

    @NotNull(message = "price is required")
    @Positive(message = "price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "price must have at most 8 digits before and 2 after the decimal point")
    private BigDecimal price;

    @NotNull(message = "stockQuantity is required")
    @Min(value = 0, message = "stockQuantity cannot be negative")
    private Integer stockQuantity;
}
