package com.ecommerce.inventory.service;

import com.ecommerce.inventory.dto.InventoryRequest;
import com.ecommerce.inventory.dto.InventoryResponse;
import com.ecommerce.inventory.entity.Inventory;
import com.ecommerce.inventory.entity.ProcessedOrder;
import com.ecommerce.inventory.event.OrderPlaceEvent;
import com.ecommerce.inventory.exception.InventoryNotFoundException;
import com.ecommerce.inventory.mapper.InventoryMapper;
import com.ecommerce.inventory.repository.InventoryRepository;
import com.ecommerce.inventory.repository.ProcessedOrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final InventoryMapper inventoryMapper;
    private final ProcessedOrderRepository processedOrderRepository;

    public InventoryResponse checkInventory(String skuCode) {
        Inventory inventory = inventoryRepository.findBySkuCode(skuCode).orElseThrow(() -> new InventoryNotFoundException(skuCode));
        return inventoryMapper.toResponse(inventory);
    }

    public InventoryResponse addInventory(InventoryRequest inventoryRequest) {
        Inventory inventory = inventoryMapper.toEntity(inventoryRequest);
        Inventory savedInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponse(savedInventory);
    }
    @Transactional
    public void updateStock(OrderPlaceEvent event){
        if (processedOrderRepository.existsByOrderId(event.getOrderId())){
            //here order_id already processed, so it will return from here
            return;
        }
       Inventory inventory= inventoryRepository.findBySkuCode(event.getSkuCode()).orElseThrow(()->new InventoryNotFoundException(event.getSkuCode()));
       Integer availableQuantity=inventory.getQuantity();
       Integer orderQuantity=event.getQuantity();
       if (availableQuantity<orderQuantity){
           throw new RuntimeException("insufficient stock for this skuCode");
       }

        inventory.setQuantity(availableQuantity-orderQuantity);
        inventoryRepository.save(inventory);

        //here processed data save in different table for implement idempotent
        ProcessedOrder processed=new ProcessedOrder();
        processed.setOrderId(event.getOrderId());
        processed.setProcessAt(LocalDateTime.now());
        processedOrderRepository.save(processed);
    }


}
