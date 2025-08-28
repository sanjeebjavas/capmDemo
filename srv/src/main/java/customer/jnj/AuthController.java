// package customer.jnj;

// import java.util.Map;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// @RestController
// @RequestMapping("/api")
// public class AuthController {

//     @Autowired
//     private JwtUtil jwtUtil;

//     @PostMapping("/login")
//     public ResponseEntity<?> login(@RequestBody Map<String, String> user) {
//         String username = "admin";
//         String password = "admin";

//         // Dummy check — replace with real user validation
//         if ("admin".equals(username) && "admin".equals(password)) {
//             String token = jwtUtil.generateToken(username);
//             return ResponseEntity.ok(Map.of("token", token));
//         } else {
//             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
//         }
//     }

//     @GetMapping("/secure")
//     public ResponseEntity<String> secureEndpoint() {
//         return ResponseEntity.ok("You have accessed a secured endpoint!");
//     }
// }

