package pe.edu.vallegrande.ms_infraestructura.infrastructure.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.ms_infraestructura.application.services.IWaterBoxService;
import pe.edu.vallegrande.ms_infraestructura.infrastructure.dto.request.DemoLoginRequest;

import java.util.Base64;
import java.util.Map;

/**
 * ¡PELIGRO! Demo de Broken Authentication (OWASP).
 * Exposición de tokens por URL y tokens predecibles.
 */
@RestController
@RequestMapping("/api/v1/demo")
@RequiredArgsConstructor
public class BrokenAuthDemoRest {

    private final IWaterBoxService waterBoxService;

    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "adminSecret123";

    /**
     * VULNERABILIDAD 1: El token se devuelve diseñado para ser usado en la URL.
     * VULNERABILIDAD 2: El token es el nombre base64.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody DemoLoginRequest request) {
        if (ADMIN_USER.equals(request.getUsername()) && ADMIN_PASS.equals(request.getPassword())) {
            
            String tokenQuebradoBase64 = Base64.getEncoder().encodeToString(request.getUsername().getBytes());
            String enlaceInseguro = "http://localhost:8084/api/v1/demo/water-boxes/list?token=" + tokenQuebradoBase64;

            return ResponseEntity.ok(Map.of(
                    "message", "Autenticación exitosa",
                    "toma_tu_enlace_inseguro", enlaceInseguro
            ));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Credenciales incorrectas"));
    }

    /**
     * VULNERABILIDAD 3: Sensitive Data in Query String. 
     * Recibe parámetros de sesión críticos por la URL a simple vista (?token=...).
     */
    @GetMapping("/water-boxes/list")
    public ResponseEntity<?> insecureListWaterBoxes(@RequestParam(value = "token", required = false) String token) {
        
        if (token == null || token.isBlank()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "No enviaste un token en la URL (?token=...)"));
        }

        try {
            byte[] decodedBytes = Base64.getDecoder().decode(token);
            String usuarioDecodificado = new String(decodedBytes);

            if (!ADMIN_USER.equals(usuarioDecodificado)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "Acceso denegado. No eres el admin."));
            }

            // Exito: Devolver la misma lista activa que WaterBoxRest devuelve
            return ResponseEntity.ok(waterBoxService.getAllActive());
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Token Base64 inválido"));
        }
    }
}
