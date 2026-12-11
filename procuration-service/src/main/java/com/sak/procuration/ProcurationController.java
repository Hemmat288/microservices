package com.sak.procuration;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import feign.FeignException;

@RestController
@RequestMapping("/procurations")
public class ProcurationController {

    private final ProcurationRepository repository;
    private final CustomerClient customerClient;

    public ProcurationController(ProcurationRepository repository, CustomerClient customerClient) {
        this.repository = repository;
        this.customerClient = customerClient;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Procuration procuration) {
        CustomerDto customer;
        try {
            customer = customerClient.getCustomer(procuration.getCustomerId());
        } catch (FeignException.NotFound e) {
            return ResponseEntity.badRequest()
                    .body("Customer " + procuration.getCustomerId() + " does not exist");
        }
        if (customer == null) { // fallback answered: customer-service is down
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Customer service is unavailable right now, please try again later");
        }
        if (procuration.getIssueDate() == null) {
            procuration.setIssueDate(LocalDate.now());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(procuration));
    }

    @GetMapping
    public List<Procuration> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProcurationDetails> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(p -> {
                    CustomerDto customer = customerClient.getCustomer(p.getCustomerId());
                    String note = (customer == null)
                            ? "customer details temporarily unavailable"
                            : null;
                    return ResponseEntity.ok(new ProcurationDetails(p, customer, note));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public record ProcurationDetails(Procuration procuration, CustomerDto customer, String note) {
    }
}
