package com.example.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


import com.example.dto.ApiDto;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ApiService {
    
    ApiDto apiDto = new ApiDto(); 

    public ApiDto endereco(String cep){ //instancia a classe ApiDto e retorna o endereço do cep

        try {
            HttpClient cliente = HttpClient.newHttpClient(); // leva o request para o servidor e recebe a resposta do servidor
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://viacep.com.br/ws/" +cep+"/json/")).build(); // pega a informação do cep e transforma em uma url para fazer a requisição  
            HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString()); // envia a requisição e recebe a resposta do servidor (tipo String) 
            
            ObjectMapper objectMapper = new ObjectMapper(); // desserializa a resposta para um objeto da classe ApiDto
            apiDto = objectMapper.readValue(response.body(), ApiDto.class); // mapear a resposta da requisição http para a classe ApiDto 
            String jsonFormatado = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(apiDto);
            System.out.println(jsonFormatado);
        } catch (Exception e) {
            System.out.println("Erro ao fazer a requisição: " + e.getMessage());    
            
        }
        return apiDto; 
    }
}
