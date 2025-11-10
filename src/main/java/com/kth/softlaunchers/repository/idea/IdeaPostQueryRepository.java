package com.kth.softlaunchers.repository.idea;

import com.kth.softlaunchers.dto.idea.IdeaPostSearchRequest;
import com.kth.softlaunchers.dto.idea.IdeaPostSimpleResponse;
import com.kth.softlaunchers.entity.idea.IdeaPost;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class IdeaPostQueryRepository {
    private final JPAQueryFactory queryFactory;


//    public Page<IdeaPostSimpleResponse> findAll(IdeaPostSearchRequest request,
//                                                Integer page, Integer size, String sortBy, String sortDir) {
//
//    }
//
//    public Page<IdeaPost> findMyIdeas(Long userId, Pageable pageable) {
//        queryFactory
//                .select(new QIdeaPost())
//    }
}
