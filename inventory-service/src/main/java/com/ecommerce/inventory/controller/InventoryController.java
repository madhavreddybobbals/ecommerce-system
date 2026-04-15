package com.ecommerce.inventory.controller;

import com.ecommerce.inventory.service.InventoryIService;
import com.ecommerce.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")

public class InventoryController {
//    @Autowired  do constructor injection for beter fperformance
    private InventoryService service;

    public InventoryController (InventoryService service ){
        this.service = service;
    }
    @PostMapping("/add")

    public ResponseEntity <String> addStock
            (@RequestParam Long productId, @RequestParam int quanntity){

        service.addStock(productId,quanntity);
        return ResponseEntity.ok("stockAdded");
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Integer> getStock(@PathVariable Long productId){
        return ResponseEntity.ok(service.getStock(productId));
    }
    @PutMapping("/reduce")
    public ResponseEntity<String> reduceStock(
            @RequestParam Long productId,
            @RequestParam int quantity,
            @RequestParam Long orderId) {

        service.reduceStock(productId, quantity,orderId);
        return ResponseEntity.ok("Stock reduced");
    }


}
/*
1) LAZY / EAGER → when to load
2) JOIN FETCH → how to load
3) BATCH FETCH → how many at once

LAZY/EAGER → timing
JOIN FETCH → SQL join
BATCH FETCH → grouping queries


join fetch is good it runs 1 query

spring.jpa.properties.hibernate.default_batch_fetch_size=10

Instead of 100 queries:

Hibernate does:
→ 10 products per query

TOTAL = 1 + 10 queries ✅
| Situation                    | Use         |
| ---------------------------- | ----------- |
| Default                      | LAZY        |
| Need related data in one API | JOIN FETCH  |
| Many LAZY loads              | BATCH FETCH |

 */