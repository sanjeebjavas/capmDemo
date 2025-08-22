package customer.jnj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import java.util.*;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		localVerify();
		System.out.println("hello");
	}


	public static void localVerify(){
		


       // String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJteS1hcHAiLCJzdWIiOiJ1c2VyMTIzIiwicm9sZSI6ImFkbWluIiwiaWF0IjoxNjkzNzYwODAwLCJleHAiOjE2OTM3NjQ0MDB9.<signature>";
        String secret = "your-secret-key";

        try {

			//Algorithm algorithm = Algorithm.HMAC256(secret);
			Algorithm algorithm = Algorithm.HMAC256(secret);

       /*  String token = JWT.create()
            .withIssuer("my-app")
            .withSubject("user123")
            .withClaim("role", "admin")
            .withIssuedAt(new Date())
            .withExpiresAt(new Date(System.currentTimeMillis() + 3600_000)) // 1 hour expiry
            .sign(algorithm);
            System.out.println("token = "+token);
			*/
            JWTVerifier verifier = JWT.require(algorithm)
                .withIssuer("my-app") // Optional: match expected issuer
                .build();
            String token ="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJteS1hcHAiLCJzdWIiOiJ1c2VyMTIzIiwicm9sZSI6ImFkbWluIiwiaWF0IjoxNzU1NzU1MTcyLCJleHAiOjE3NTU3NTg3NzJ9.Bey2klCpHdL3R9wqfe-mbifK9tiIMthS08ufZDLXCUQ";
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

	