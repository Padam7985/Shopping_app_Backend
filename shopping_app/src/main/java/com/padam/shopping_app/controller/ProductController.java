package com.padam.shopping_app.controller;

import com.padam.shopping_app.model.Product;
import com.padam.shopping_app.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<Product> getById(@PathVariable("productId") int id){
        Product product= productService.getById(id);
        if(product.getId() >0)
            return ResponseEntity.ok(product);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte []> getImageByProduct(@PathVariable int id){
        Product product= productService.getById(id);
        if(product.getId() >0)
            return new  ResponseEntity<>(product.getImageData(),HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        Product savedProduct= null;
        try {
            savedProduct = productService.addOrUpdateProduct(product, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<String> addOrUpdateProduct(@PathVariable int id, @RequestPart Product product , @RequestPart MultipartFile imageFile){
        Product updatedProduct= null;
        try{
            updatedProduct=productService.addOrUpdateProduct(product,imageFile);
            return new ResponseEntity<>("updated",HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>("failed",HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product product= productService.getById(id);
        if(product != null){
            productService.deleteById(id);
            return new ResponseEntity<>("deleted" ,HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("failed", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        List<Product> products= productService.searchProduct(keyword);
        System.out.println("searching by keyword=" + keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}
