package com.pragma.eventprocessing.service;

import com.pragma.eventprocessing.domain.Event;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class EventProcessingService {

    @CircuitBreaker(name = "eventProcessing", fallbackMethod = "fallbackProcessEvent")
    @Retry(name = "eventProcessing")
    public Mono<Void> processEvent(Event event) {
        // Simulate processing
        return Mono.fromRunnable(() -> {
            System.out.println("Processing event: " + event);
        }).then();
    }

    public Mono<Void> fallbackProcessEvent(Event event, Throwable throwable) {
        System.out.println("Fallback: " + throwable.getMessage());
        return Mono.empty();
    }
}