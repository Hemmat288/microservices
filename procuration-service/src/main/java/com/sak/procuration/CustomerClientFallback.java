package com.sak.procuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import feign.FeignException;

@Component
public class CustomerClientFallback implements FallbackFactory<CustomerClient> {

    private static final Logger log = LoggerFactory.getLogger(CustomerClientFallback.class);

    @Override
    public CustomerClient create(Throwable cause) {
        return id -> {
            if (cause instanceof FeignException.NotFound notFound) {
                throw notFound;
            }
            log.warn("customer-service unavailable for customer {} -> fallback. cause: {}", id, cause.toString());
            return null; // null = "we could not find out"
        };
    }
}
