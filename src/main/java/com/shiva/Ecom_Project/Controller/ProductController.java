package com.shiva.Ecom_Project.Controller;

import com.shiva.Ecom_Project.Model.Product;
import com.shiva.Ecom_Project.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/getAll")
    public ResponseEntity<List<Product>> getAll(){
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Product> get(@PathVariable int id){
        return new ResponseEntity<>(service.find(id), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Product> add(@RequestBody Product product){
        service.save(product);
        return new ResponseEntity<>(service.find(product.getId()),HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Product> update(@RequestBody Product product, @PathVariable int id){
        product.setId(id);
        service.save(product);
        return new ResponseEntity<>(service.find(product.getId()),HttpStatus.OK);
    }

    @DeleteMapping("delete/{id}")
    public String delete(@PathVariable int id){
        service.delete(id);
        return "Product deleted Successfully";
    }
}
