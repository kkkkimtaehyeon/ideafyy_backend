package com.kth.softlaunchers.spec;

import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.kth.softlaunchers.enums.idea.IdeaCategory;
import org.springframework.data.jpa.domain.Specification;

public class IdeaPostSpecification {

    public static Specification<IdeaPost> withCategory(IdeaCategory category) {
        return (root, query, cb) -> {
            if (category == null) return null;
            return cb.equal(root.get("category"), category);
        };
    }

    public static Specification<IdeaPost> withKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) return null;
            return cb.like(root.get("title"), "%" + keyword + "%");
        };
    }

    public static Specification<IdeaPost> isNotDeleted() {
        return (root, query, cb) -> cb.isFalse(root.get("isDeleted"));
    }

}