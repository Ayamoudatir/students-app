package ma.enset.studentsapp.repositories;

import ma.enset.studentsapp.entities.Product;
import org.hibernate.annotations.Parameter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepositoriy extends JpaRepository<Product,Long> {
       List<Product> findByNameContains(String mc);

       @Query("select p from Product p where p.name like :x")
       List<Product> search(String x);

       List<Product> findByPriceGreaterThanEqual(double price);

       @Query("select p from Product p where p.price > :x ")
       List<Product> plusgrand(@Param("x") double price);

    String name(String name);
}
