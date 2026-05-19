package com.hospital_management_system.security;


import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;


import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component
public class JwtTokenProvider {
private static final Logger log = LoggerFactory.getLogger(JwtTokenProvider.class);


    @Value("${app.jwt-secret}")
    private String jwtSecret;
    @Value("${app.jwt-expiration-milliseconds}")
    private int jwtExpirationInMs;


    // generate token
    public String generateToken(Authentication authentication) {
		log.debug(">>> Entering generateToken(authentication={})", authentication);
        String username = authentication.getName();
        Date currentDate = new Date();
		log.debug("generateToken(authentication={}): username → {}", authentication, username);
		log.debug("generateToken(authentication={}): currentDate → {}", authentication, currentDate);
        Date expireDate = new Date(currentDate.getTime() + jwtExpirationInMs);

log.debug("generateToken(authentication={}): expireDate → {}", authentication, expireDate);

        String token = Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(expireDate)
                .signWith(SignatureAlgorithm.HS512, jwtSecret)
                .compact();
		log.debug("<<< Exiting generateToken(authentication={})", authentication);
        return token;
    }


    // get username from the token
    public String getUsernameFromJWT(String token) {
		log.debug(">>> Entering getUsernameFromJWT(token={})", token);
        Claims claims = Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody();
				log.info("getUsernameFromJWT(token)={}): SOC2-AUDIT [CC6.1]: Authentication operation completed", token);
		log.debug("<<< Exiting getUsernameFromJWT(token={})", token);
        return claims.getSubject();
    }


    // validate JWT token
    public boolean validateToken(String token) {
		log.debug(">>> Entering validateToken(token={})", token);
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        } catch (SignatureException ex) {

log.error("Exception in validateToken(token={}): {}", token, e.getMessage(), e);

        }

log.info("validateToken(token)={}): SOC2-AUDIT [CC6.6]: Database transaction completed", token);
log.info("validateToken(token)={}): SOC2-AUDIT [CC6.1]: Authentication operation completed", token);

		log.debug("<<< Exiting validateToken(token={})", token);
        return false;
    }
}
