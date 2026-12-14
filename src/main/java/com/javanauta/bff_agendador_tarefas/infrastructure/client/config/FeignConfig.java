package com.javanauta.bff_agendador_tarefas.infrastructure.client.config;


import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;

@Configurable
public class FeignConfig {

    @Bean
    public FeignError feignError(){
        return new FeignError();
    }
}
