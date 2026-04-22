package com.hms.user.UserMS.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.apache.tomcat.Jar;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    private static final long JWT_TOKEN_VALIDITY = 18*60*60;
    private static final String SECRET_KEY = "anusansha4512@kurmiamainasinghaorlaHABArhaisa5781064sabhijeetkumarorfulchankumarpatelgmailpatelGroupOrlahaYuthClumNiew7512laha@gma629903654oatek";

    public String generateToken(UserDetails userDetails){
        Map<String, Object> claims = new HashMap<>();
        CustomUserDetails user = (CustomUserDetails) userDetails;
        claims.put("id",user.getId());
        claims.put("email",user.getEmail());
        claims.put("role",user.getRole());
        claims.put("name",user.getName());
        claims.put("profileId",user.getProfileId());
        return doGenerateToken(claims,user.getUsername());
    }

    public String doGenerateToken(Map<String,Object> claims, String subject){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+JWT_TOKEN_VALIDITY*1000))
                .signWith(key(), SignatureAlgorithm.HS512)
                .compact();
    }

    public Key key(){
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

}
