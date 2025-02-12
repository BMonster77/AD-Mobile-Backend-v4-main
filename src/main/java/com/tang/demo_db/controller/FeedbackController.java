package com.tang.demo_db.controller;

import com.tang.demo_db.dto.FeedbackDTO;
import com.tang.demo_db.entity.Feedback;
import com.tang.demo_db.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    // 用户提交反馈
    @PostMapping("/submit")
    public ResponseEntity<String> submitFeedback(@RequestBody FeedbackDTO feedbackDTO) {
        feedbackService.saveFeedback(feedbackDTO);
        return ResponseEntity.ok("Feedback submitted successfully!");
    }

    // 获取用户的所有反馈
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FeedbackDTO>> getUserFeedback(@PathVariable Long userId) {
        List<FeedbackDTO> feedbackList = feedbackService.getUserFeedback(userId);
        return ResponseEntity.ok(feedbackList);
    }
}
