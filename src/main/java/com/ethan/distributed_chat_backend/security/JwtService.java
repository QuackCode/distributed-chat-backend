package com.ethan.distributed_chat_backend.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.Date;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;

@Service
public class JwtService {

    private static final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(
                    "thisIsASecretKeyForJwtAuthentication12345".getBytes()
            );

    private static final long JWT_EXPIRATION =
            Duration.ofDays(1).toMillis();

    public String generateToken(String username) {

        return Jwts.builder().subject(username).issuedAt(
                new Date()).expiration(new Date(System.currentTimeMillis()
                + JWT_EXPIRATION)).signWith(SECRET_KEY).compact();
    }

    public String extractUsername(String token) {

        Claims claims = Jwts.parser().verifyWith(
                SECRET_KEY).build().parseSignedClaims(token).getPayload();

        return claims.getSubject();
    }

    public boolean isTokenValid(String token) {

        try {

            Jwts.parser().verifyWith(
                    SECRET_KEY).build().parseSignedClaims(token);

            return true;

        } catch (JwtException e) {

            return false;

        }

    }
}
