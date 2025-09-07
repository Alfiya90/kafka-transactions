package com.example.transfer_service.controller;

import com.example.transfer_service.model.TransferModel;
import com.example.transfer_service.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {

    @Autowired
    TransferService transferService;

    @PostMapping("/transfer")
    private boolean sendMoney(@RequestBody TransferModel transferModel) {
        return transferService.transfer(transferModel);
    }
}
