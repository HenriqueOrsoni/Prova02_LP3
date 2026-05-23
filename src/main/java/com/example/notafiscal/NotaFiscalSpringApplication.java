package com.example.notafiscal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.notafiscal", "Pck_Model", "Pck_DAO", "Pck_Persistencia", "Pck_Controller"})
public class NotaFiscalSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotaFiscalSpringApplication.class, args);
    }
}
