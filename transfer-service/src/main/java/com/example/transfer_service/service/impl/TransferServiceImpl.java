package com.example.transfer_service.service.impl;

import com.example.core.DepositRequestEvent;
import com.example.core.WithdrawalRequestEvent;
import com.example.transfer_service.model.TransferModel;
import com.example.transfer_service.persistance.TransferEntity;
import com.example.transfer_service.persistance.TransferRepository;
import com.example.transfer_service.service.TransferService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Slf4j
@Service
public class TransferServiceImpl implements TransferService {
    @Autowired
    KafkaTemplate<String, Object> kafkaTemplate;
    @Autowired
    RestTemplate restTemplate;
    @Autowired
    TransferRepository repository;

    @Override
    @Transactional("transactionManager")
    public boolean transfer(TransferModel transferModel) {
        TransferEntity entity = TransferEntity.builder()
                .senderId(transferModel.getSenderId())
                .recepientId(transferModel.getRecepientId())
                .amount(transferModel.getAmount())
                .build();

        String uuid = UUID.randomUUID().toString();
        WithdrawalRequestEvent withdrawalRequestEvent = WithdrawalRequestEvent.builder()
                .uuid(uuid)
                .senderId(transferModel.getRecepientId())
                .recepientId(transferModel.getRecepientId())
                .amount(transferModel.getAmount())
                .build();
        DepositRequestEvent depositRequestEvent = DepositRequestEvent.builder()
                .uuid(uuid)
                .senderId(transferModel.getRecepientId())
                .recepientId(transferModel.getRecepientId())
                .amount(transferModel.getAmount())
                .build();

        try{
            repository.save(entity);
            kafkaTemplate.send("withdraw-money-topic", withdrawalRequestEvent);
            log.info("sent event in withdraw-money-topic.");

            callRemoteServer();

            kafkaTemplate.send("deposit-money-topic", depositRequestEvent);
            log.info("sent event in deposit-money-topic.");
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
           throw  new RuntimeException();
        }
    }

    private void callRemoteServer() {
        String url = "http://localhost:8090/200";
        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, null, String.class);
            if(HttpStatus.OK.value() == response.getStatusCode().value()) {
                log.info(String.format("Resived response -> %s", response.getBody()));
            }
        } catch (Exception e){
            log.error("Error when calling a remote service");
            throw new RuntimeException();
        }
    }

}
