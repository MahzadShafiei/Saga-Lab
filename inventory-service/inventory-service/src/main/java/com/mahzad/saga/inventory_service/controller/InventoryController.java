package com.mahzad.saga.inventory_service.controller;

import com.mahzad.saga.inventory_service.dto.InventoryRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RequestMapping("/inventory")
@RestController
public class InventoryController {

    @PostMapping("/reserve")
    public String reserve(@RequestBody InventoryRequest inventoryRequest) {
        System.out.println("Reserve Product: "+ inventoryRequest.productId());

        if(inventoryRequest.quantity()>10)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "NotEnoughInventory");

        return "inventory reserved";
    }
}
