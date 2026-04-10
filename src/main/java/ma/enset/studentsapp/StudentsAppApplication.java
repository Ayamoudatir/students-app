package ma.enset.studentsapp;

import ma.enset.studentsapp.entities.Product;
import ma.enset.studentsapp.repositories.ProductRepositoriy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class StudentsAppApplication  implements CommandLineRunner {
    @Autowired
    ProductRepositoriy productRepositoriy;
    public static void main(String[] args) {

        SpringApplication.run(StudentsAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //productRepositoriy.save(new Product(null, "laptop", 133, 2));
        //productRepositoriy.save(new Product(null, "Captop", 13, 3));
        //productRepositoriy.save(new Product(null, "Naptop", 1332, 4));
        //utiliser findAll
        List<Product> products = productRepositoriy.findAll();
        products.forEach(p-> {
            System.out.println(p.toString());
        });

     Product product = productRepositoriy.findById(Long.valueOf(1)).get();
        System.out.println("************");
        System.out.println(product.getId());
        System.out.println(product.getName());
        System.out.println(product.getQuantity());
        System.out.println("************");
        System.out.println("************+++++++++++++");

        List<Product> productsList = productRepositoriy.findByNameContains("C");
        productsList.forEach(p->{
            System.out.println(p);
        });
        System.out.println("************+++++++++++++");
        List<Product> productsList2 = productRepositoriy.search("%C%");
        productsList2.forEach(p->{
            System.out.println(p);
        });
        System.out.println("************+++++++++++++");
        List<Product> productsList3= productRepositoriy.findByPriceGreaterThanEqual(100);
        productsList3.forEach(p->{
            System.out.println(p);
        });
        System.out.println("************+++++++++++++");
        List<Product> productList4= productRepositoriy.plusgrand(100);
        productList4.forEach(p->{
            System.out.println(p);
        });








    }


}
