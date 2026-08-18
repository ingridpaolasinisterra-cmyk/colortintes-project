package com.colortintes.controller;
import com.colortintes.auth.AuthService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
/** REST Controller de Autenticación @author Kimberly Bustos */
@RestController @RequestMapping("/api/auth") @CrossOrigin(origins = "*")
public class AuthController {
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        String[] result = AuthService.autenticar(body.get("usuario"), body.get("contrasena"));
        Map<String, Object> resp = new HashMap<>();
        if (result != null) {
            resp.put("success", true); resp.put("mensaje", "Autenticación exitosa");
            resp.put("usuario", result[1]); resp.put("rol", result[2]);
        } else {
            resp.put("success", false); resp.put("mensaje", "Credenciales inválidas");
        }
        return resp;
    }
    @PostMapping("/registro")
    public Map<String, Object> registro(@RequestBody Map<String, String> body) {
        boolean ok = AuthService.registrar(body.get("usuario"), body.get("contrasena"), body.getOrDefault("rol", "vendedor"));
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", ok); resp.put("mensaje", ok ? "Registro exitoso" : "Error en registro");
        return resp;
    }
}
