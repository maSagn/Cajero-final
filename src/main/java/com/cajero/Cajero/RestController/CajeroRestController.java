
package com.cajero.Cajero.RestController;

import com.cajero.Cajero.JPA.Result;
import com.cajero.Cajero.Service.ServiceCajero;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("cajeroapi")
public class CajeroRestController {
    
    @Autowired
    private ServiceCajero serviceCajero;
    
    @GetMapping
    public ResponseEntity ObtenerDatos() {
        
        Result result = serviceCajero.ObtenerDatos();
        return ResponseEntity.ok(result);
    }
    
    @PostMapping
    public ResponseEntity Retirar(@RequestParam double monto) {
        
        Result result = serviceCajero.Retirar(monto);
        return ResponseEntity.ok(result);
    }
    
}
