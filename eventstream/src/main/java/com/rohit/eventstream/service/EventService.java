package com.rohit.eventstream.service;

import com.rohit.eventstream.model.Event;
import com.rohit.eventstream.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    // SimpMessagingTemplate is thread-safe — safe to call from scheduled tasks
    private final SimpMessagingTemplate messagingTemplate;

    public Event saveAndBroadcast(Event event) {
        Event saved = eventRepository.save(event);
        messagingTemplate.convertAndSend("/topic/events", saved);
        return saved;
    }

    public List<Event> getRecentEvents() {
        // DB query returns newest-first; reverse so response is oldest → newest
        List<Event> events = new ArrayList<>(eventRepository.findTop100ByOrderByTimestampDesc());
        java.util.Collections.reverse(events);
        return events;
    }

    public List<Event> filterEvents(String type, String source) {
        if (type != null && source != null) {
            return eventRepository.findByTypeAndSource(type, source);
        }
        if (type != null) {
            return eventRepository.findByType(type);
        }
        if (source != null) {
            return eventRepository.findBySource(source);
        }
        return getRecentEvents();
    }
}
