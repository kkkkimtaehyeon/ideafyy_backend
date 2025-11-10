package com.kth.softlaunchers.controller.idea;

import com.kth.softlaunchers.enums.idea.IdeaCategory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/idea-categories")
@RestController
public class IdeaCategoryController {

    @GetMapping
    public ResponseEntity<?> getIdeaCategories() {
        return ResponseEntity.ok(IdeaCategory.getAllByDisplayName());
    }
}
