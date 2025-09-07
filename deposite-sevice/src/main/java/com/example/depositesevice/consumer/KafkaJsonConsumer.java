package com.example.depositesevice.consumer;


import com.example.core.DepositRequestEvent;

import com.example.depositesevice.exception.NonRetryableException;
import com.example.depositesevice.exception.RetryableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
@KafkaListener(topics = "deposit-money-topic", groupId = "amount-deposit-event")
public class KafkaJsonConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaJsonConsumer.class);

    /*KafkaHandler позволяет автоматически определять тип сообщения и мапить в нужный метод*/
    @KafkaHandler
    @Transactional
    public void jsonConsume(DepositRequestEvent depositRequestEvent) {
        LOGGER.info(String.format("Resived response -> %s", depositRequestEvent));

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

