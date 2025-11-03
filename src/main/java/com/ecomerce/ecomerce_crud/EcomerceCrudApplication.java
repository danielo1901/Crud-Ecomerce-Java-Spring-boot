package com.ecomerce.ecomerce_crud;

import org.apache.tomcat.util.http.parser.MediaType;
import org.hibernate.mapping.List;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;

@SpringBootApplication
public class EcomerceCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcomerceCrudApplication.class, args);
	}

	@Bean
    public HttpMessageConverter<Object> customJackson2HttpMessageConverter() {
        MappingJackson2HttpMessageConverter jsonConverter = new MappingJackson2HttpMessageConverter();
        jsonConverter.setSupportedMediaTypes(java.util.List.of(
            org.springframework.http.MediaType.APPLICATION_JSON,
            org.springframework.http.MediaType.valueOf("application/json;charset=UTF-8")
        ));
        return jsonConverter;
    }

}
