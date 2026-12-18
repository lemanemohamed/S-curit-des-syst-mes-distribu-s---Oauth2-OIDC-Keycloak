package enset.ma.inventoryservice.web;

import enset.ma.inventoryservice.entities.Product;
import enset.ma.inventoryservice.repositories.ProductRepos;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {
    private ProductRepos productRepos;

    public ProductRestController(ProductRepos productRepos) {
        this.productRepos = productRepos;
    }
    @GetMapping
    public List<Product> getallproduct(){
       return productRepos.findAll();
    };
    @GetMapping("/{id}")
    public Product getproductbyId(@PathVariable String id){
        return productRepos.findById(id).get();
    };
}
