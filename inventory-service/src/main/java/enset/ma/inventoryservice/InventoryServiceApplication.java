package enset.ma.inventoryservice;

import enset.ma.inventoryservice.entities.Product;
import enset.ma.inventoryservice.repositories.ProductRepos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(ProductRepos productRepos){
        return args -> {
            productRepos.save(Product.builder().name("phone").price(2343).quantity(23).build());
            productRepos.save(Product.builder().name("printer").price(654).quantity(34).build());
            productRepos.save(Product.builder().name("tele").price(543).quantity(544).build());
        };
    }
}
