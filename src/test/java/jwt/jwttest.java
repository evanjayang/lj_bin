package jwt;


import io.jsonwebtoken.*;
import org.junit.Test;

import javax.xml.crypto.Data;
import java.util.Date;

import static java.lang.System.currentTimeMillis;
import static java.lang.System.setOut;


public class jwttest {

    @Test
    public void gen(){
        long futureTime = System.currentTimeMillis() + 720000; // 当前时间 + 12 分钟
        Date futureDate = new Date(futureTime);
        JwtBuilder jwtBuilder =Jwts.builder();
        String jwtToken =jwtBuilder
                .setHeaderParam("typ","JWT")
                .setHeaderParam("alg","HS256")
                .claim("username","tom")
                .setSubject("admin-test")
                .setExpiration(new Date(currentTimeMillis()+720000))
                .signWith(SignatureAlgorithm.HS256,"ywj666")
                .compact();
        System.out.println(jwtToken);

    }

    @Test
    public void paser(){
        String token="eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1c2VySWQiOjF9.US9OM4-Kl2gAJhWnSMZSbigDr2MSGCIOT5a74qm5xjs";
        JwtParser jwtParser=Jwts.parser();
        Jws<Claims> claimsJws=jwtParser.setSigningKey("ywj666").parseClaimsJws(token);
        Claims claims=claimsJws.getBody();
        System.out.println(claims.get("empId"));
    }
}
