package org.generation.controller;

import org.generation.model.Products;
import org.generation.service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/api/products")// http://localhost:8080/api/products
public class ProductsController {
    private final ProductsService productsService;

    @Autowired
    public ProductsController(ProductsService productsService){
        this.productsService = productsService;
    }

    @GetMapping //http://localhost:8080/api/products
    public List<Products> getAllProducts(){
        return productsService.getAllProducts();
    }
    @GetMapping(path="/{productId}") //http://localhost:8080/api/products/2
    public Products getProductById(@PathVariable("productId")Long id){
        return productsService.getProductsById(id);
    }

    @PostMapping // http://localhost:8080/api/products
    public Products addProduct(@RequestBody Products product){
        return productsService.addProduct(product);
    }

    @DeleteMapping(path="/{productId}") //http://localhost:8080/api/products/2
    public Products deleteProductById(@PathVariable("productId")Long id) {
        return productsService.deleteProductById(id);
    }

    @PutMapping("/{productId}") // http://localhost:8080/api/products/2 tiene un body
    public Products updateProduct (@PathVariable("productId") Long id, @RequestBody Products product){
        return productsService.updateProductById(id, product);
    }
}
