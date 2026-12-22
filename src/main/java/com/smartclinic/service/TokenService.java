package com.smartclinic.service;
import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys; import javax.crypto.SecretKey; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service; import java.nio.charset.StandardCharsets; import java.util.Date;
@Service public class TokenService {
 @Value("${app.jwt.secret}") private String secret; @Value("${app.jwt.expiration-ms}") private long expiration;
 public String generateToken(String email,String role){Date now=new Date(); return Jwts.builder().subject(email).claim("role",role).issuedAt(now).expiration(new Date(now.getTime()+expiration)).signWith(getSigningKey()).compact();}
 public SecretKey getSigningKey(){return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));}
 public boolean validateToken(String token){try{Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(clean(token));return true;}catch(JwtException|IllegalArgumentException e){return false;}}
 public String getEmail(String token){return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(clean(token)).getPayload().getSubject();}
 public String getRole(String token){return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(clean(token)).getPayload().get("role",String.class);}
 private String clean(String token){return token!=null&&token.startsWith("Bearer ")?token.substring(7):token;}
}
