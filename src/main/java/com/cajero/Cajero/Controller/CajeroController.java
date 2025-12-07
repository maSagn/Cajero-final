package com.cajero.Cajero.Controller;

import com.cajero.Cajero.ML.Cajero;
import com.cajero.Cajero.ML.Result;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

@Controller
@RequestMapping("cajero")
public class CajeroController {

    @GetMapping
    public String Index(Model model) {

        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:8080/cajeroapi";

        ResponseEntity<Result<Cajero>> responseEntity = restTemplate.exchange(url,
                HttpMethod.GET, null,
                new ParameterizedTypeReference<Result<Cajero>>() {

        });

        if (responseEntity.getStatusCode() == HttpStatusCode.valueOf(200)) {

            Result result = responseEntity.getBody();

            model.addAttribute("datos", result);
        }

        return "CajeroIndex";
    }

    @PostMapping("retirar")
    public String Retirar(@RequestParam("monto") double monto,
            Model model) {

        if (monto < 0) {
            model.addAttribute("error", "No puedes ingresar cantidades negativas");
        }

        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:8080/cajeroapi?monto=" + monto;

        ResponseEntity<Result<Cajero>> responseEntity = restTemplate.exchange(url,
                HttpMethod.POST, null,
                new ParameterizedTypeReference<Result<Cajero>>() {

        });

        if (responseEntity.getStatusCode() == HttpStatusCode.valueOf(200)) {
            //model.addAttribute("cajero", new Cajero());

            Result result = responseEntity.getBody();

            model.addAttribute("resultado", result);

            //Volver a cargar los datos del cajero
            ResponseEntity<Result<Cajero>> responseEntityDatos = restTemplate.exchange(url,
                    HttpMethod.GET, null,
                    new ParameterizedTypeReference<Result<Cajero>>() {

            });

            if (responseEntityDatos.getStatusCode() == HttpStatusCode.valueOf(200)) {

                Result resultDatos = responseEntityDatos.getBody();

                model.addAttribute("datos", resultDatos);
            }

        }

        return "CajeroIndex";
    }

}
