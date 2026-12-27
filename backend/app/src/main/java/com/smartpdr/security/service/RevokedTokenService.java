package com.smartpdr.security.service;

import com.smartpdr.common.security.JwtUtils;
import com.smartpdr.security.entity.RevokedToken;
import com.smartpdr.security.repository.RevokedTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RevokedTokenService {

    private final RevokedTokenRepository revokedTokenRepository;
    private final JwtUtils jwtUtils;

    @Transactional
    public void revokeToken(String token) {
        UUID tokenId = jwtUtils.extractTokenId(token);

        if (revokedTokenRepository.existsById(tokenId)) {
            return;
        }

        RevokedToken revokedToken = new RevokedToken(
                tokenId,
                jwtUtils.extractExpiration(token)
        );

        revokedTokenRepository.save(revokedToken);
    }

    public boolean isTokenRevoked(String token) {
        UUID tokenId = jwtUtils.extractTokenId(token);
        return revokedTokenRepository.existsById(tokenId);
    }
}