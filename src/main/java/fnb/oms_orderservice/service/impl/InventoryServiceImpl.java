package fnb.oms_orderservice.service.impl;

import fnb.oms_orderservice.dto.InventoryItemRequest;
import fnb.oms_orderservice.dto.InventoryItemResponse;
import fnb.oms_orderservice.entity.InventoryItem;
import fnb.oms_orderservice.exception.ResourceNotFoundException;
import fnb.oms_orderservice.repository.InventoryItemRepository;
import fnb.oms_orderservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryItemRepository inventoryItemRepository;

    @Override
    public List<InventoryItemResponse> getAllItems() {
        return inventoryItemRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public InventoryItemResponse getItemById(Long itemId) {
        return toResponse(findItem(itemId));
    }

    @Override
    @Transactional
    public InventoryItemResponse createItem(InventoryItemRequest request) {
        InventoryItem item = InventoryItem.builder().build();
        applyRequest(item, request);
        return toResponse(inventoryItemRepository.save(item));
    }

    // If an order changes this item's stock at the same moment, @Version makes one of the two
    // fail with a 409 instead of silently overwriting the other's stock level
    @Override
    @Transactional
    public InventoryItemResponse updateItem(Long itemId, InventoryItemRequest request) {
        InventoryItem item = findItem(itemId);
        applyRequest(item, request);
        return toResponse(inventoryItemRepository.save(item));
    }

    private InventoryItem findItem(Long itemId) {
        return inventoryItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found."));
    }

    private void applyRequest(InventoryItem item, InventoryItemRequest request) {
        item.setItemName(request.getItemName().trim());
        item.setDescription(request.getDescription());
        item.setPrice(request.getPrice());
        item.setStockQuantity(request.getStockQuantity());
    }

    private InventoryItemResponse toResponse(InventoryItem item) {
        return InventoryItemResponse.builder()
                .itemId(item.getItemId())
                .itemName(item.getItemName())
                .description(item.getDescription())
                .price(item.getPrice())
                .stockQuantity(item.getStockQuantity())
                .build();
    }
}
