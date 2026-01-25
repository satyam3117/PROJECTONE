package com.projectone.inventory_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.projectone.inventory_service.service.InventroyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventroyService inventroyService;
    
    @GetMapping("/{sku-code}")
    @ResponseStatus(org.springframework.http.HttpStatus.OK)
    public boolean isInStock(@PathVariable("sku-code") String skuCode) {

               return inventroyService.isInStock(skuCode)  ;
    }


}