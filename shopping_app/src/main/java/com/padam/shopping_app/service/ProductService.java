package com.padam.shopping_app.service;

import com.padam.shopping_app.model.Product;
import com.padam.shopping_app.repo.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private Repo repo;

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getById(int id) {
       return repo.findById(id).orElse(new Product());
    }

    public Product addOrUpdateProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        return repo.save(product);
    }

    public List<Product> searchProduct(String keyword) {
        return repo.searchProducts(keyword);
    }

    public void deleteById(int id) {
         repo.deleteById(id);
    }
}
