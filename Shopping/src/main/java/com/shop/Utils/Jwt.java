package com.shop.Utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class Jwt {
    private static String signkey="itlujunjieABCDEF123654789ZXSYQM98745621453HIHohohaffaasdad";
    private static Long expire=43200000L;

    //生成token
    public static String geyJwt(Map<String,Object> claims){
        String jwt = Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS256, signkey)
                .setExpiration(new Date(System.currentTimeMillis() + expire))
                .compact();
        return jwt;
    }

    //解析token
    public static Claims parseJwt(String jwt){
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(signkey)
                .build()
                .parseClaimsJws(jwt)
                .getBody();
                return claims;
    }
}
