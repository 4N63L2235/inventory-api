package com.portafolio.inventoryapi.controller;
import com.portafolio.inventoryapi.service.ProductService;
import com.portafolio.inventoryapi.dto.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
 private final ProductService service;
 public ProductController(ProductService service){this.service=service;}
 @PostMapping public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
    @GetMapping public List<ProductResponse> all(){return service.all();}
    @GetMapping("/{id}") public ProductResponse get(@PathVariable Long id){return service.get(id);}
    @PutMapping("/{id}") public ProductResponse update(@PathVariable Long id,@Valid @RequestBody ProductRequest r){return service.update(id,r);}
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
    @PostMapping("/{id}/stock/add") public ProductResponse add(@PathVariable Long id,@Valid @RequestBody StockRequest r){return service.addStock(id,r.quantity());}
    @PostMapping("/{id}/stock/remove") public ProductResponse remove(@PathVariable Long id,@Valid @RequestBody StockRequest r){return service.removeStock(id,r.quantity());}
    @GetMapping("/search") public List<ProductResponse> search(@RequestParam String q){return service.search(q);}
    @GetMapping("/low-stock") public List<ProductResponse> lowStock(){return service.lowStock();}
}
