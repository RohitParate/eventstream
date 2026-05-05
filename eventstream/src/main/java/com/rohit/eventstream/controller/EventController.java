package com.rohit.eventstream.controller;

import com.rohit.eventstream.dto.EventRequest;
import com.rohit.eventstream.model.Event;
import com.rohit.eventstream.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @PostMapping
    public ResponseEntity<Event> createEvent(@Valid @RequestBody EventRequest request) {
        Event event = Event.builder()
                .type(request.getType())
                .source(request.getSource())
                .payload(request.getPayload())
                .build();
        return ResponseEntity.ok(eventService.saveAndBroadcast(event));
    }

    @GetMapping("/recent")
    public ResponseEntity<List<Event>> getRecentEvents() {
        return ResponseEntity.ok(eventService.getRecentEvents());
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Event>> filterEvents(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String source) {
        return ResponseEntity.ok(eventService.filterEvents(type, source));
    }
}
