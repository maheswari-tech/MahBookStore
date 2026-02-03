package com.MahBookStore.backend.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    private static final String JWT_SECRET =
            "mahbookstore_secret_key_which_is_long_and_secure_12345";

    private static final long JWT_EXPIRATION = 86400000; // 1 day

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(JWT_SECRET.getBytes());
    }

    public String generateToken(String email) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + JWT_EXPIRATION);

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String getEmail(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}


// package com.MahBookStore.backend.security;

// import io.jsonwebtoken.*;
// import io.jsonwebtoken.security.SignatureException;
// import io.jsonwebtoken.security.Keys;
// import org.springframework.stereotype.Component;
// import java.security.Key;
// import java.util.Date;


// @Component
// public class JwtTokenProvider {

//     private final String jwtSecret = "yourSecretKeyForSigningTheTokenMustBeVeryLongAndSecure";
//     private final long jwtExpirationDate = 3600000; // 1 hour

//     public String generateToken(String email) {
//         Date currentDate = new Date();
//         Date expireDate = new Date(currentDate.getTime() + jwtExpirationDate);

//         return Jwts.builder()
//                 .setSubject(email)
//                 .setIssuedAt(new Date())
//                 .setExpiration(expireDate)
//                 .signWith(key(), SignatureAlgorithm.HS256)
//                 .compact();
//     }

//     private Key key() {
//         return Keys.hmacShaKeyFor(jwtSecret.getBytes());
//     }

//     public String getEmail(String token) {
//         return Jwts.parserBuilder()
//                 .setSigningKey(key())
//                 .build()
//                 .parseClaimsJws(token)
//                 .getBody()
//                 .getSubject();
//     }

//     public boolean validateToken(String token) {
//         try {
//             Jwts.parserBuilder().setSigningKey(key()).build().parse(token);
//             return true;
//         } catch (JwtException | IllegalArgumentException e) {
//             return false;
//         }
//     }
// }
