package com.code.security.Test_Security.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    private final String secretKey;

    public JwtService() {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
            SecretKey sk = keyGen.generateKey();
            secretKey = Base64.getEncoder().encodeToString(sk.getEncoded());
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30)) // 30 minutes
                .and()
                .signWith(getKey())
                .compact();
    }

    private SecretKey getKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    // ==================================================
    // EXTRACT USERNAME FROM TOKEN
    // ==================================================
    public String extractUserName(String token) {
        // To get the username, we need to extract ALL claims from the token
        // first, then read the "sub" (subject) claim which holds the username.
        // Remember: in generateToken() we set .subject(username),
        // so the username is stored in the "sub" field of the payload.

        Claims claims = extractAllClaims(token);
        // 👆 Decode the token → verify signature → return the payload (claims)

        return claims.getSubject();
        // 👆 .getSubject() reads the "sub" field from the payload.
        //    Token payload: {"sub": "john", "iat": ..., "exp": ...}
        //    getSubject() returns: "john"
    }

    // ==================================================
    // VALIDATE TOKEN
    // ==================================================
    public boolean validateToken(String token, UserDetails userDetails) {
        // Two things to check:
        // 1. Does the username in the token match the user from the database?
        // 2. Has the token expired?

        final String userName = extractUserName(token);
        // 👆 Extract the username from the token (e.g., "john")

        return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
        // 👆 Check 1: userName.equals(userDetails.getUsername())
        //    Does the token's username ("john") match the DB user's username ("john")?
        //    This ensures the token belongs to the right user.
        //
        //    Check 2: !isTokenExpired(token)
        //    Is the token still within its 30-minute validity window?
        //    "!" means NOT expired = still valid.
        //
        //    Both must be true → token is valid ✅
        //    Either is false → token is invalid ❌
    }

    // ==================================================
    // HELPER: Check if the token has expired
    // ==================================================
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
        // 👆 Get the expiration date from the token, then check:
        //    "Is the expiration date BEFORE the current date/time?"
        //
        //    Example:
        //    Token expires at: 10:30 PM
        //    Current time:     10:45 PM
        //    10:30 is BEFORE 10:45 → true → token IS expired
        //
        //    Token expires at: 10:30 PM
        //    Current time:     10:15 PM
        //    10:30 is NOT before 10:15 → false → token is NOT expired (still valid)
    }

    // ==================================================
    // HELPER: Extract the expiration date from the token
    // ==================================================
    private Date extractExpiration(String token) {
        Claims claims = extractAllClaims(token);
        // 👆 Decode the token to get all claims

        return claims.getExpiration();
        // 👆 .getExpiration() reads the "exp" field from the payload.
        //    Token payload: {"sub": "john", "iat": ..., "exp": 1710457800}
        //    Returns this as a Date object.
    }

    // ==================================================
    // CORE HELPER: Decode the token and extract ALL claims
    // ==================================================
    private Claims extractAllClaims(String token) {
        // This is the MOST IMPORTANT helper method.
        // It takes the JWT string, verifies its signature, and returns
        // the decoded payload (claims).

        return Jwts.parser()
                // 👆 Create a JWT parser (the opposite of builder).
                //    builder() creates tokens, parser() reads them.

                .verifyWith(getKey())
                // 👆 "Use this secret key to VERIFY the token's signature."
                //    The parser takes the header + payload, hashes them with
                //    the secret key, and checks if the result matches the
                //    signature in the token.
                //
                //    If someone tampered with the token (changed the username,
                //    changed the expiry, etc.), the signature won't match,
                //    and this will throw a SignatureException.

                .build()
                // 👆 Build the configured parser.

                .parseSignedClaims(token)
                // 👆 Parse the JWT string and verify its signature.
                //    Input: "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqb2huIiw..."
                //
                //    What happens internally:
                //    1. Split by "." into [header, payload, signature]
                //    2. Decode header and payload from Base64
                //    3. Recalculate: HMAC-SHA256(header + "." + payload, secretKey)
                //    4. Compare with the signature in the token
                //    5. If match → token is authentic ✅
                //       If no match → throws exception ❌
                //
                //    Possible exceptions:
                //    - SignatureException: token was tampered with
                //    - ExpiredJwtException: token has expired
                //    - MalformedJwtException: token format is invalid

                .getPayload();
                // 👆 Return just the payload (claims) part.
                //    Returns a Claims object containing:
                //    {"sub": "john", "iat": 1710456000, "exp": 1710457800}
    }
}
