package fnb.oms_orderservice.service;

import fnb.oms_orderservice.dto.InventoryItemRequest;
import fnb.oms_orderservice.dto.InventoryItemResponse;

import java.util.List;

public interface InventoryService {
    List<InventoryItemResponse> getAllItems();
    InventoryItemResponse getItemById(Long itemId);
    InventoryItemResponse createItem(InventoryItemRequest request);
    InventoryItemResponse updateItem(Long itemId, InventoryItemRequest request);
}
