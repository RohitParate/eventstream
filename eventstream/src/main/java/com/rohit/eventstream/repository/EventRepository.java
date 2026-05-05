package com.rohit.eventstream.repository;

import com.rohit.eventstream.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findTop100ByOrderByTimestampDesc();

    List<Event> findByTypeAndSource(String type, String source);

    List<Event> findByType(String type);

    List<Event> findBySource(String source);
}
