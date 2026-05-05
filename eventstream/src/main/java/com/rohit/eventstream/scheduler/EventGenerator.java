package com.rohit.eventstream.scheduler;

import com.rohit.eventstream.model.Event;
import com.rohit.eventstream.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class EventGenerator {

    private final EventService eventService;

    private static final String[] TYPES = {"INFO", "WARN", "ERROR"};
    private static final String[] SOURCES = {"AUTH_SERVICE", "PAYMENT_SERVICE", "ORDER_SERVICE"};

    // Random is fine here — this runs on a single scheduler thread
    private final Random random = new Random();

    @Scheduled(fixedRate = 2000)
    public void generateEvent() {
        String type = TYPES[random.nextInt(TYPES.length)];
        String source = SOURCES[random.nextInt(SOURCES.length)];

        Event event = Event.builder()
                .type(type)
                .source(source)
                .payload(String.format("{\"message\":\"Auto-generated %s event from %s\"}", type, source))
                .build();

        eventService.saveAndBroadcast(event);
    }
}
