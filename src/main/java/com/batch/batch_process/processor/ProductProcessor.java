package com.batch.batch_process.processor;

import com.batch.entity.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ProductProcessor implements ItemProcessor<Product, Product> {


    @Override
    public Product process(Product product) {

        log.info("Processing product: {}", product.getProductCode());


        // Example validation
        if (product.getPrice() == null || product.getPrice() <= 0) {

            log.error("Invalid product price for: {}",
                    product.getProductCode());

            return null; // skip this record
        }


        // Transformation
        product.setStatus(
                product.getStatus().toUpperCase()
        );


        return product;
    }
}
