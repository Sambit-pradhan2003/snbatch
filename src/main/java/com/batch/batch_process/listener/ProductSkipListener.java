package com.batch.batch_process.listener;


import com.batch.entity.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.SkipListener;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class ProductSkipListener implements SkipListener<Product, Product> {


    @Override
    public void onSkipInRead(Throwable t) {

        log.error("Record skipped during read", t);
    }


    @Override
    public void onSkipInProcess(Product product, Throwable t) {

        log.error("Product skipped during processing: {}",
                product.getProductCode(),
                t);
    }


    @Override
    public void onSkipInWrite(Product product, Throwable t) {

        log.error("Product skipped during writing: {}",
                product.getProductCode(),
                t);
    }
}
