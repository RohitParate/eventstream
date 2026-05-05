package com.rohit.eventstream.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventRequest {

    @NotBlank(message = "type is required")
    private String type;

    @NotBlank(message = "source is required")
    private String source;

    private String payload;
}
