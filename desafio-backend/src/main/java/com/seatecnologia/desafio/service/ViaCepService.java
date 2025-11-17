package com.seatecnologia.desafio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.Map;

@Service
public class ViaCepService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    private static final String VIA_CEP_URL = "https://viacep.com.br/ws/{cep}/json/";
    
    @SuppressWarnings("unchecked")
    public Map<String, Object> consultarCep(String cep) {
        try {
            // Remove máscara do CEP
            cep = cep.replaceAll("[^0-9]", "");
            
            if (cep.length() != 8) {
                System.out.println("CEP inválido: " + cep);
                return null;
            }
            
            String url = UriComponentsBuilder.fromUriString(VIA_CEP_URL)
                    .buildAndExpand(cep)
                    .toUriString();
            
            ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
            
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Map<String, Object> endereco = response.getBody();
                if (!endereco.containsKey("erro")) {
                    return endereco;
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao consultar CEP " + cep + ": " + e.getMessage());
        }
        
        return null;
    }
}