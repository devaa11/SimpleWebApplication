package com.devthenext.SimpleWebApplication.service;

import com.devthenext.SimpleWebApplication.models.Product;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class ProductService {

    List<Product> products = new ArrayList<>(
            Arrays.asList(
                    new Product(101,"Iphone",70000),
                    new Product(102,"Canon Camera",50000)
            ));

    public List<Product> getProduct(){
        return products;
    }

    public Product getProductById(int prodId) {
        return  products.stream()
                .filter(p -> p.getProdId() == prodId).findFirst().get();
    }

    public void addProduct(Product product){
          products.add(product);
    }

    public void  udpateProduct(Product product){
        int index=0;
        for(int i=0;i<products.size();i++)
            if(products.get(i).getProdId() == product.getProdId())
                index=i;
        products.set(index,product);
    }

    public  void  deleteProduct(int prodId){
        int index=0;
        for(int i=0;i<products.size();i++)
            if(products.get(i).getProdId() == prodId)
                index=i;
        products.remove(index);
    }
}
