package com.du.rabbitmq1.repository;

import com.du.rabbitmq1.entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<MessageEntity, Long> {}

