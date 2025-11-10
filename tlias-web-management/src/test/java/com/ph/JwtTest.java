package com.ph;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    //Generate JWT
    @Test
    public void testGenerateJwt(){
        Map<String, Object> dataMap=new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");
        String jwt = Jwts.builder().signWith(SignatureAlgorithm.HS256, "cGg=")
                .addClaims(dataMap)
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))//Set expiration time to 1 hour
                .compact();//Generate JWT
        System.out.println(jwt);
    }

    @Test
    public void testParseJwt(){
        String token="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc2MjY4MTEyNH0.c87KmImy16UvCDupl1fboVy9z09AwzLRDjnmeBJlwWU";
        Claims claims = Jwts.parser().setSigningKey("cGg=")//Set the signing key
                .parseClaimsJws(token)//Parse the JWT
                .getBody();//Get the body
        System.out.println(claims);
    }


}
