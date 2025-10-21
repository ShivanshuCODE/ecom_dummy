package com.shiva.Ecom_Project.Service;

import com.shiva.Ecom_Project.Model.Product;
import com.shiva.Ecom_Project.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public List<Product> getAll() {
        return repo.findAll();
    }

    public void save(Product product) {
        repo.save(product);
    }

    public Product find(int id) {
        return repo.findById(id).orElse(new Product());
    }


    public void delete(int id) {
        repo.deleteById(id);
    }
}
