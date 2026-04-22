package com.hms.GatewayMs.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;


@Component
public class TokenFilter extends AbstractGatewayFilterFactory<TokenFilter.Config>
{
    private static final String SECRET_KEY = "anusansha4512@kurmiamainasinghaorlaHABArhaisa5781064sabhijeetkumarorfulchankumarpatelgmailpatelGroupOrlahaYuthClumNiew7512laha@gma629903654oatek";

    public TokenFilter(){
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange,chain)->{
            String path = exchange.getRequest().getPath().toString();
            if(path.equals("/user/login") || path.equals("/user/register"))

            { return chain.filter(exchange.mutate().request(r->r.header("X-Secret-Key",
                        "SECRET")).build());
            }
            HttpHeaders header = exchange.getRequest().getHeaders();
            if(!header.containsKey(HttpHeaders.AUTHORIZATION)){
                throw new RuntimeException("Authorization header is missing");
            }

            String authHeader = header.getFirst(HttpHeaders.AUTHORIZATION);
            if(authHeader==null|| !authHeader.startsWith("Bearer ")){
                throw new RuntimeException("Authorization header is Invalid");
            }


            String token = authHeader.substring(7);
            try{
                Claims claims = Jwts.parserBuilder()
                        .setSigningKey(SECRET_KEY.getBytes())
                        .build()
                        .parseClaimsJws(token)
                        .getBody();
                exchange.mutate().request(r->r.header("X-Secret-Key",
                        "SECRET")).build();

            } catch(Exception e){
                throw new RuntimeException("Token is invalid");
            }
            return chain.filter(exchange);
        };
    }


    public static class Config{

    }

}
