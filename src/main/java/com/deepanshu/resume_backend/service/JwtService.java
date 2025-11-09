package com.deepanshu.resume_backend.service;

import java.security.Key;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.deepanshu.resume_backend.exception.impl.InvalidJwtKeyException;
import com.deepanshu.resume_backend.exception.impl.UnauthorizedException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.InvalidKeyException;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService {
    private final Key key;
    private final long expirationMs;

    public JwtService(@Value("${jwt.secret}") String secret,
                      @Value("${jwt.expiration-ms}") long expirationMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.expirationMs = expirationMs;
    }

    public String generateToken(String subject) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationMs);
        try{
            return Jwts.builder().subject(subject).issuedAt(now).expiration(expiryDate).signWith(getSecretKey(key)).compact();
        } catch (InvalidKeyException e) {
            throw new InvalidJwtKeyException("Invalid JWT key", e);
        }
    }

    public String validateAndGetSubject(String token) {
        try {
            Jws<Claims> claims = Jwts.parser().verifyWith((SecretKey) key).build().parseSignedClaims(token);
            return claims.getPayload().getSubject();
        } catch (JwtException e) {
            throw new UnauthorizedException("Invalid or expired JWT token", e);
        }
    }

    SecretKey getSecretKey(Key key) {
        return Jwts.SIG.HS256.key().build();
    }
}
