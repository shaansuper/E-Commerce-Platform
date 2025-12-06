package com.avishek.EcommerceBackEnd.service;

import com.avishek.EcommerceBackEnd.model.Product;
import com.avishek.EcommerceBackEnd.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;
    public List<Product> getAllProducts() {
        return repo.findAll();

    }


    public Product addProduct(Product p, MultipartFile image) throws IOException {
        p.setImageName(image.getOriginalFilename());
        p.setImageType(image.getContentType());
        p.setImageData(image.getBytes());

        return repo.save(p);
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(new Product(null));
    }

    public Product updateProductById(Product product, MultipartFile image) throws  IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());

        return repo.save(product);


    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> getProductsByKeyWord(String keyword) {
        System.out.println("searching by: "+keyword+" from service");
        return  repo.getProductsByKeyWord(keyword);

    }
}
