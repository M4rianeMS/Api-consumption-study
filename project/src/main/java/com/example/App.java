package com.example;
import java.io.IOException;
import com.example.service.ApiService;

public class App 
{
    public static void main( String[] args ) throws IOException, InterruptedException{

        ApiService apiService = new ApiService();
        
            try {
                apiService.endereco("01001000");
            } catch (Exception e) {
                e.printStackTrace();
            }

    }
}
