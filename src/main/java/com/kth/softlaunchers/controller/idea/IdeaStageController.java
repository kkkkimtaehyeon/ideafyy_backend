package com.kth.softlaunchers.controller.idea;

import com.kth.softlaunchers.enums.idea.IdeaStage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/idea-stages")
@RestController
public class IdeaStageController {

    @GetMapping
    public ResponseEntity<?> getIdeaStages() {
        return ResponseEntity.ok(IdeaStage.getAllByDisplayName());
    }
}
