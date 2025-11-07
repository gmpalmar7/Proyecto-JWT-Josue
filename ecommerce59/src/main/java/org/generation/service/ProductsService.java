package org.generation.service;

import org.generation.model.Products;
import org.generation.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductsService {

    private final ProductsRepository productsRepository;

    //inyeccion de dependencias. Que consumir lo que necesitamos sin necesidad de saber como se construye
    @Autowired
    public ProductsService(ProductsRepository productsRepository){
        this.productsRepository = productsRepository;
    }

    public List<Products>getAllProducts(){
        return productsRepository.findAll();
    }

    public Products getProductsById (Long id){
        return productsRepository.findById(id).orElseThrow(
                ()-> new IllegalArgumentException("El producto con el id: " + id + "no existe")
        );

    }

    //create
    public Products addProduct(Products product){
        return productsRepository.save(product);
    }

    //update
    public Products updateProductById(Long id, Products updatedProduct){
        Optional<Products> optionalProduct = productsRepository.findById(id);
        if(optionalProduct.isEmpty()) throw new IllegalArgumentException("El producto con el id: " + id + " no existe");
        //obteniendo el producto de la bd

        Products productDB = optionalProduct.get();
        if (updatedProduct.getName()!=null) productDB.setName(updatedProduct.getName());
        if (updatedProduct.getDescription()!=null) productDB.setDescription(updatedProduct.getDescription());
        if (updatedProduct.getQuantity()!=null) productDB.setQuantity(updatedProduct.getQuantity());
        return productsRepository.save(productDB);
    }

//delete
    public Products deleteProductById(Long id){
        Products tmp = null;
        if(!productsRepository.existsById(id)) return tmp;
        tmp = productsRepository.findById(id).get();
        productsRepository.deleteById(id);
        return tmp;
    }

}