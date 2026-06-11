package com.pragma.eventprocessing.handler;

import com.pragma.eventprocessing.domain.Event;
import com.pragma.eventprocessing.service.EventProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import static org.springframework.web.reactive.function.server.ServerResponse.ok;

@Component
public class EventProcessingHandler {

    private final EventProcessingService eventProcessingService;

    @Autowired
    public EventProcessingHandler(EventProcessingService eventProcessingService) {
        this.eventProcessingService = eventProcessingService;
    }

    public Mono<ServerResponse> processEvent(ServerRequest request) {
        Mono<Event> eventMono = request.bodyToMono(Event.class);
        return eventMono.flatMap(event -> {
            eventProcessingService.processEvent(event);
            return ok().contentType(MediaType.APPLICATION_JSON)
                   .body(Mono.just("Event processed successfully"), String.class);
        });
    }
}