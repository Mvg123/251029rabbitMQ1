package com.du.rabbitmq1.repository;

import com.du.rabbitmq1.entity.ProductMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductMessageRepository extends JpaRepository<ProductMessage, Long> {}


