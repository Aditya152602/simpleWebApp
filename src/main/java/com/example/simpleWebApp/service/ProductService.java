package com.example.simpleWebApp.service;

import com.example.simpleWebApp.model.Product;
import com.example.simpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

//    List<Product> products = new ArrayList<>(Arrays.asList(
//            new Product(101,"VIVO",10000),
//            new Product(102,"OPPO",200000),
//            new Product(103,"APPLE",300000)));

    public List<Product> getProducts(){
        return repo.findAll();

    }
    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(new Product());

    public void addProduct(Product prod){
        repo.save(prod);
        }
    }

    public void updateProduct(Product prod) {
        int index=0;
        for(int i=0;i<products.size();i++)
            if(products.get(i).getProdId() == prod.getProdId())
                index =i;

        products.set(index,prod);
    }

    public void deleteProduct(int prodId) {
        int index=0;
        for(int i=0;i<products.size();i++)
            if(products.get(i).getProdId() == prodId)
                index =i;
        products.remove(index);
    }
}
