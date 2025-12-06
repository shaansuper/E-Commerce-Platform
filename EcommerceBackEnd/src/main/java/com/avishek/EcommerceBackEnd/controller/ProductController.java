package com.avishek.EcommerceBackEnd.controller;


import com.avishek.EcommerceBackEnd.model.Product;
import com.avishek.EcommerceBackEnd.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:5173/")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){
        Product p = service.getProductById(id);

        if(p!=null){
            return new ResponseEntity<>(p,HttpStatus.OK);
        }

        else
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);

    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product , @RequestPart MultipartFile imageFile){
        try {
            Product p = service.addProduct(product,imageFile);
            return new ResponseEntity<>(p,HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int id){
        Product product = service.getProductById(id);
        return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
    }

    @PutMapping("product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product,@RequestPart MultipartFile imageFile){
        try {
            Product updatedProduct = service.updateProductById(product,imageFile);
            return  new ResponseEntity<>("Updated",HttpStatus.OK);
        } catch (IOException e) {
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public  ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product product = service.getProductById(id);

        if(product!=null){
            service.deleteProduct(id);
            return  new ResponseEntity<>("deleted",HttpStatus.OK);

        }
        else
            return  new ResponseEntity<>("Invalid Product",HttpStatus.NOT_FOUND);


    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> getProductByKeyWord(@RequestParam String keyword){
        List<Product> getProducts = service.getProductsByKeyWord(keyword);
        if(!(getProducts.isEmpty())){
            return new ResponseEntity<>(getProducts,HttpStatus.OK);
        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }



}
