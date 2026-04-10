package ma.enset.studentsapp.web;


import ma.enset.studentsapp.entities.Product;
import ma.enset.studentsapp.repositories.ProductRepositoriy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ProductRestService {
   @Autowired
    private ProductRepositoriy productRepositoriy;

   @GetMapping("/products")
   public List<Product> products(){
      return productRepositoriy.findAll();
   }
    @GetMapping("/products/{id}")
    public Product plusgrand(@PathVariable Long id){
        return productRepositoriy.findById(id).get();
    }
    @GetMapping("/products/price/{price}")
    public List<Product> findByPriceGreaterThanEqual(@PathVariable double price){
       return productRepositoriy.findByPriceGreaterThanEqual(price);
    }


}
