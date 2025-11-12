package lk.ijse.cmjd.researchtracker.auth;

import lk.ijse.cmjd.researchtracker.auth.dto.*;
import lk.ijse.cmjd.researchtracker.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<AuthResponse>> signup(@RequestBody SignupRequest req) {
        return ResponseEntity.ok(ApiResponse.of("User registered", authService.signup(req)));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest req) {
        return ResponseEntity.ok(ApiResponse.of("Login successful", authService.login(req)));
    }
}
