package customer.jnj.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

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
    @PostMapping("/verifyToken")
    public String verifyToken(){
         try(){
            
        JWTVerifier verifier = JWT.require(algorithm)
                .withIssuer("my-app") // Optional: match expected issuer
                .build();
            String token =getToken();
            DecodedJWT jwt = verifier.verify(token);

            System.out.println("Subject: " + jwt.getSubject());
            System.out.println("Issuer: " + jwt.getIssuer());
            System.out.println("Expires At: " + jwt.getExpiresAt());

            // Extract custom claims
            String role = jwt.getClaim("role").asString();
            System.out.println("Role: " + role);

            // If you have a list of permissions
            List<String> permissions = jwt.getClaim("permissions").asList(String.class);
            System.out.println("Permissions: " + permissions);

        } catch (Exception e) {
            System.out.println("Invalid token: " + e.getMessage());
        }

    }
}

