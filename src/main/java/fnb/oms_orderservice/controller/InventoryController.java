package fnb.oms_orderservice.controller;

import fnb.oms_orderservice.dto.InventoryItemRequest;
import fnb.oms_orderservice.dto.InventoryItemResponse;
import fnb.oms_orderservice.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    // Public — GET on /api/inventory/** needs no token (see SecurityConfig)
    @GetMapping
    public List<InventoryItemResponse> getAllItems() {
        return inventoryService.getAllItems();
    }

    @GetMapping("/{itemId}")
    public InventoryItemResponse getItemById(@PathVariable Long itemId) {
        return inventoryService.getItemById(itemId);
    }

    // ADMIN only — enforced in SecurityConfig
    @PostMapping
    public ResponseEntity<InventoryItemResponse> createItem(@Valid @RequestBody InventoryItemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inventoryService.createItem(request));
    }

    // ADMIN only — replaces the item's details and stock level (e.g. to restock)
    @PutMapping("/{itemId}")
    public InventoryItemResponse updateItem(@PathVariable Long itemId,
                                            @Valid @RequestBody InventoryItemRequest request) {
        return inventoryService.updateItem(itemId, request);
    }
}
