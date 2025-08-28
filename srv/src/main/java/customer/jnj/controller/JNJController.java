package customer.jnj.controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

import com.auth0.jwt.JWT;



import java.util.*;

import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/jnj")
public class JNJController {

      @GetMapping("/createToken")
    public String getToken() {
        String secret = "your-secret-key";
        Algorithm algorithm = Algorithm.HMAC256(secret);
        String token = JWT.create()
            .withIssuer("my-app")
            .withSubject("user123")
            .withClaim("role", "admin")
            .withIssuedAt(new Date())
            .withExpiresAt(new Date(System.currentTimeMillis() + 3600_000)) // 1 hour expiry
            .sign(algorithm);

         return "Token = " + token ;
    }

    @GetMapping("/verifyToken")

    public String verifyTokenGWTnbn(){

        String role="";
        String secret = "your-secret-key";

        Algorithm algorithm=Algorithm.HMAC256(secret);
         try{

        JWTVerifier verifier = JWT.require(algorithm)
                .withIssuer("my-app") // Optional: match expected issuer
                .build();
            String token ="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJteS1hcHAiLCJzdWIiOiJ1c2VyMTIzIiwicm9sZSI6ImFkbWluIiwiaWF0IjoxNzU1ODYyOTM4LCJleHAiOjE3NTU4NjY1Mzh9.eiPn8fTgzoLfR0hCAjGV-6mO3Ru2bpPRsWD_0Cy6QRc";
            //System.out.println(token);
            DecodedJWT jwt = verifier.verify(token);

            System.out.println("Subject: " + jwt.getSubject());
            System.out.println("Issuer: " + jwt.getIssuer());
            System.out.println("Expires At: " + jwt.getExpiresAt());

            // Extract custom claims
            role = jwt.getClaim("role").asString();
            System.out.println("Role: " + role);

            // If you have a list of permissions
            List<String> permissions = jwt.getClaim("permissions").asList(String.class);
            System.out.println("Permissions: " + permissions);
            return role;

        } catch (Exception e) {
            return  e.getMessage();
        }
       

    }
}

