package com.jaganCode.jaganCart.seed;

import com.jaganCode.jaganCart.entity.Product;
import com.jaganCode.jaganCart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductSeeder implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {

        if(productRepository.count() == 0){
            List<Product> demoProducts = List.of(new Product(null,"Apple Iphone 15",799d,"Smart Phone A16 boinic chip" ,4.3,"Amazon",5,20,"Phones",List.of("/products/iPhone.jpeg")),
                    new Product(null,"Samsung Galaxy S23",699d,"Smart Phone SnapDragon 8 Gen 2" ,4.5,"Flipkart",4,15,"Phones",List.of("/products/samsungS23.jpeg")),
                    new Product(null,"OnePlus 11",599d,"Smart Phone SnapDragon 8 Gen 2" ,4.2,"Amazon",3,10,"Phones",List.of("/products/oneplus11.jpeg")),
                    new Product(null,"Google Pixel 7",649d,"Smart Phone Google Tensor G2" ,4.0,"Flipkart",4,12,"Phones",List.of("/products/googlePixel7.jpeg")),
                    new Product(null,"Sony WH-1000XM5",349d,"Wireless Noise-Cancelling Headphones" ,4.6,"Amazon",6,25,"Headphones",List.of("/products/Sony WH-1000XM5.jpeg")),
                    new Product(null,"Dell XPS 13",999d,"13-inch Laptop with Intel i7" ,4.4,"Flipkart",2,8,"Laptops",List.of("/products/Dell XPS 13.jpeg")),
                    new Product(null,"Apple MacBook Air M2",1199d,"13-inch Laptop with M2 Chip" ,4.7,"Amazon",5,18,"Laptops",  List.of("/products/Apple MacBook Air M2.jpeg")),
                    new Product(null,"Samsung QLED 4K TV",1299d,"55-inch Smart TV" ,4.5,"Flipkart",3,10,"Televisions", List.of("/products/Samsung QLED 4K TV.jpeg")),
                    new Product(null,"Bose SoundLink Revolve",199d,"Portable Bluetooth Speaker" ,4.3,"Amazon",4,15,"Speakers", List.of("/products/Bose SoundLink Revolve.jpeg")),
                    new Product(null,"Canon EOS R6",2499d,"Full-Frame Mirrorless Camera" ,4.8,"Flipkart",2,5,"Cameras", List.of("/products/Canon EOS R6.jpeg"))
            );

            this.productRepository.saveAll(demoProducts);
            System.out.println("Demo products seeded successfully.");
        }else{
            System.out.println("Products already exist. Seeding skipped.");
        }
    }
}
