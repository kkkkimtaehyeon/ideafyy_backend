package com.kth.softlaunchers.repository.user;

import com.kth.softlaunchers.entity.user.User;
import com.nimbusds.openid.connect.sdk.federation.trust.TrustChainSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    Optional<User> findByEmail(String email);

}
