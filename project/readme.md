# Estudo de Consumo de API REST com Java

Este repositório contém um exercício prático focado no aprendizado de consumo de APIs REST utilizando Java. O projeto realiza a busca de endereços a partir de um CEP utilizando a API pública do **ViaCEP**.

## Objetivos do Exercício
- Configurar e utilizar o `HttpClient` nativo do Java.
- Manipular requisições (`HttpRequest`) e respostas (`HttpResponse`) HTTP.
- Utilizar a biblioteca **Jackson** para processamento de dados JSON.
- Aplicar o conceito de **DTO (Data Transfer Object)** para mapeamento de dados.
- Praticar o tratamento de exceções em chamadas de rede.

## Tecnologias Utilizadas
- **Java 17** 
- **Maven**: Gerenciador de dependências
- **Jackson Databind**: Para converter o JSON da API em objetos Java (Desserialização).
- **HttpClient**: Cliente HTTP nativo para realizar as chamadas.

## Estrutura do Projeto
O projeto está dividido em pacotes para melhor organização:
- `com.example.dto`: Contém a classe `ApiDto`, que representa a estrutura dos dados retornados pelo ViaCEP.
- `com.example.service`: Contém a classe `ApiService`, responsável pela lógica de comunicação com a API.
- `com.example`: Contém a classe `App` com o método `main` para execução do programa.

## Como Funciona

### 1. Chamada da API
A classe `ApiService` constrói uma requisição GET para a URL:
`http://viacep.com.br/ws/{cep}/json/`

### 2. Conversão de Dados (Jackson)
Utilizamos o `ObjectMapper` do Jackson para transformar o corpo da resposta (String JSON) em um objeto Java:
```java
ObjectMapper objectMapper = new ObjectMapper();
apiDto = objectMapper.readValue(response.body(), ApiDto.class);