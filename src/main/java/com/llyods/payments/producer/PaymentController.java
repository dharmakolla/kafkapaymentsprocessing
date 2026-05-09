package com.llyods.payments.producer;

import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Changed from @Controller for REST APIs
@RequestMapping("/api")
public class PaymentController {

    @Autowired 
    private AccountRepository accountRepo;

    @Autowired 
    private KafkaTemplate<String, String> kafkaTemplate; // Changed to Object or specific Event type

    @PostMapping("/payments")
    public ResponseEntity<?> processPayment(@RequestBody PaymentRequest request) {
        
        // 1. Validate Debit Account
        Account debit = accountRepo.findById(request.getDebitAccountId())
            .orElseThrow(() -> new RuntimeException("Debit account not found: " + request.getDebitAccountId()));
     
        // 2. Validate Credit Account
        Account credit = accountRepo.findById(request.getCreditAccountId())
            .orElseThrow(() -> new RuntimeException("Credit account not found: " + request.getCreditAccountId()));

        // 3. Business Logic Checks
        if ("SUSPENDED".equals(debit.getStatus())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Debit account is suspended");
        }
        
        if ("SUSPENDED".equals(credit.getStatus())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Credit account is suspended");
        }

        // 4. Generate ID and Publish Event
        String paymentId = UUID.randomUUID().toString();
        
        // Create the event using the request data
        PaymentEvent event = new PaymentEvent(
            paymentId, 
            request.getDebitAccountId(), 
            request.getCreditAccountId(), 
            request.getAmount()
        );

        kafkaTemplate.send("payments.submitted", paymentId, String.valueOf(event));

        return ResponseEntity.accepted().body(Map.of(
            "paymentId", paymentId,
            "status", "SUBMITTED"
        ));
    }

    @GetMapping("/accounts/{accountId}")
    public ResponseEntity<Account> getAccount(@PathVariable String accountId) {
        return accountRepo.findById(accountId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}