package com.tang.demo_db.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FeedbackDTO {
    @JsonProperty("user_id")
    private Long userId;
    private String context;
    private LocalDateTime time;
}
