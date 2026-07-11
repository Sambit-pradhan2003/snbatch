package com.batch.batch_process.writer;
import com.batch.entity.Product;
import com.batch.exception.BatchProcessingException;
import com.batch.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;


@Slf4j
@Component
@RequiredArgsConstructor
public class ProductWriter implements ItemWriter<Product> {


    private final ProductRepository productRepository;


    @Override
    public void write(Chunk<? extends Product> products) {

        try {

            log.info("Writing {} products into database",
                    products.size());


            productRepository.saveAll(products);


            log.info("Products saved successfully");


        } catch (Exception e) {

            log.error("Database insert failed for {} products",
                    products.size(), e);


            throw new BatchProcessingException(
                    "Failed to save products into database", e);
        }
    }
}