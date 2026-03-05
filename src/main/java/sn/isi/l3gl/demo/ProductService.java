package sn.isi.l3gl.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class ProductService {

    private final IproductRepos product;

   public ProductService(IproductRepos product) {
        this.product = product;
    }

  /*public List<Product> listProducts() {
        return product.findAll();
    }*/
 /*public Product createRandomProduct() {
        Random random = new Random();

        String[] names = {"Souris", "Clavier", "Ecran", "USB", "Disque Dur"};
        String[] descriptions = {"Solide", "Incassable", "Portable", "Rapide", "Professionnel"};

        String name = names[random.nextInt(names.length)];
        String description = descriptions[random.nextInt(descriptions.length)];
        Integer price = 1000 + random.nextInt(9000);
        int quantity = random.nextInt(20);

        Product p = new Product(name, description, price, quantity);
        return product.save(p);
    }*/

   public Product updateQuantity(Long id, Integer quantity) {
        Product p = product.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        p.setQuantity(quantity);
        return product.save(p);
    }
/*
   public long countLowStockProducts() {
        return product.countByQuantityLessThanEqual(5);
    }*/
}
