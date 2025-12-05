package com.example.server.modules;

import com.example.server.modules.dto.saludarDTO;
import com.example.server.utils.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class saludarService {
    public ResponseEntity<APIResponse> saludar(saludarDTO dto) {
        APIResponse body = new APIResponse(
                "Saludo exitoso",
                "Hola " + dto.getNombre() + " " + dto.getApellido() + ", ¿Cómo estás?",
                HttpStatus.OK
        );
        return new ResponseEntity<>(body, body.getStatus());
    }
}
