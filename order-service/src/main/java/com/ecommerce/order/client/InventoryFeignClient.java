package com.ecommerce.order.client;

import com.ecommerce.order.dto.InventoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "INVENTORY-SERVICE")
public interface InventoryFeignClient {

    @GetMapping("/api/inventory/{skuCode}")
    InventoryResponse isInStock(@PathVariable("skuCode") String skuCode);

}

