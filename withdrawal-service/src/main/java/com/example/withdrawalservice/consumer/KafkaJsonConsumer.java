package com.example.withdrawalservice.consumer;


import com.example.core.WithdrawalRequestEvent;

import com.example.withdrawalservice.exception.NonRetryableException;
import com.example.withdrawalservice.exception.RetryableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;



@Component
@KafkaListener(topics = "withdraw-money-topic", groupId = "amount-whithdrawal-event")
public class KafkaJsonConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaJsonConsumer.class);

    /*KafkaHandler позволяет автоматически определять тип сообщения и мапить в нужный метод*/
    @KafkaHandler
    @Transactional
    public void jsonConsume(WithdrawalRequestEvent withdrawalRequestEvent) {
        LOGGER.info(String.format("Resived response -> %s", withdrawalRequestEvent));

       /* if(processedEvent != null) {
            LOGGER.info(String.format("Dublicate massageId %s", messageId));
            return;
        }*/

        String url = "http://localhost:8090/200";
        try {
            /*ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, null, String.class);
            if(HttpStatus.OK.value() == response.getStatusCode().value()) {
                LOGGER.info(String.format("Resived response -> %s", response.getBody()));
            }*/
        } catch (ResourceAccessException e) {
            LOGGER.error(e.getMessage());
            throw new RetryableException(e);
        } catch (HttpServerErrorException e) {
            LOGGER.error(e.getMessage());
            throw  new NonRetryableException(e);
        }catch (Exception e) {
            LOGGER.error(e.getMessage());
            throw  new NonRetryableException(e);
        }

        try{
            /*repository.save( ProcessedEventEntity.builder()
                            .messageId(messageId)
                            .userId(user.getName())
                            .build());*/
        }catch (Exception e) {
            LOGGER.error(e.getMessage());
            throw  new NonRetryableException(e);
        }
    }
}

