package com.kth.softlaunchers.service.user;

import com.kth.softlaunchers.common.exception.UserNotFound;
import com.kth.softlaunchers.dto.user.UserDetailResponse;
import com.kth.softlaunchers.entity.user.User;
import com.kth.softlaunchers.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public User validateUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFound(userId));
    }

    @Transactional(readOnly = true)
    public UserDetailResponse getUserDetailInfo(Long userId) {
        User user = validateUser(userId);
        return new UserDetailResponse(
                user.getId(),
                user.getUsername(),
                user.getIntroduction(),
                user.getProfileImageUrl()
        );
    }
}
