package org.generation.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

//encargarse de generar el token, validar token, extraer los claims, fijar los claims, firmar el token. (es como nuestro cerrajero)
@Service
public class JwtService {

    //este va a cargar la secret key desde el aplication-properties
    @Value("${security.jwt.secret-key}")
    private String SECRET_KEY;

    //este hace lo mismo pero carga el tiempo de expiración del token
    @Value("${security.jwt.expiration-time}")
    private Long jwtExpirationTime;

    //generamos el token con el metodo builder y ponemos los claims
    public String generateToken(UserDetails userDetails){
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+jwtExpirationTime))
                .signWith(getSignKey())
                .compact();
    }

    //para validar el token.
    public boolean isValidToken(String token, UserDetails userDetails){
       final String username = extractUsername(token);
       return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    public String extractUsername(String token){
        return extractClaims(token, Claims::getSubject);
    }

    //--METODOS PRIVADOS---
    //es privado porque no será ocupado en ningun otro lugar mas que aqui.
    private boolean isTokenExpired(String token){
    return extractClaims(token, Claims::getExpiration).before(new Date()); //la expresion de los 4 puntos e sun tipo de lambda que es un metodo de referencia en progr. funcional.
    }
// la T un tipo de dato generico
    private <T> T extractClaims(String token, Function<Claims, T> claimResolver){
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
