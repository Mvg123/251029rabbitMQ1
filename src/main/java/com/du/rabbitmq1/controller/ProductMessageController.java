package com.du.rabbitmq1.controller;

import com.du.rabbitmq1.entity.ProductMessage;
import com.du.rabbitmq1.repository.ProductMessageRepository;
import com.du.rabbitmq1.service.ProductMessageProducer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-messages")
public class ProductMessageController {

    private final ProductMessageProducer producer;
    private final ProductMessageRepository repository;

    public ProductMessageController(ProductMessageProducer producer, ProductMessageRepository repository) {
        this.producer = producer;
        this.repository = repository;
    }

    @GetMapping
    public List<ProductMessage> getAllMessages() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<ProductMessage> sendMessage(@RequestBody ProductMessage message) {
        producer.sendMessage(message);

        // repository.save(message); // 필요시 주석 해제

        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }
}