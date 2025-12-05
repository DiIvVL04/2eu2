package com.example.server.modules;

import com.example.server.modules.dto.saludarDTO;
import com.example.server.utils.APIResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/saludo")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class saludarController {
    private final saludarService saludarService;
    @PostMapping("/saludar")
    public ResponseEntity<APIResponse> saludar(@RequestBody saludarDTO dto){
        return saludarService.saludar(dto);
    }
}
