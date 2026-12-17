package com.fco.orderfood.jpa;

import com.fco.orderfood.OrderfoodApplication;
import com.fco.orderfood.domain.model.Restaurante;
import com.fco.orderfood.domain.repository.RestauranteRepository;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContext;

public class ConsultaRestauranteMain {

    public static void main(String[] args) {
        ApplicationContext applicationContext = new SpringApplicationBuilder(OrderfoodApplication.class)
                .web(WebApplicationType.NONE)
                .run(args);

        RestauranteRepository repository = applicationContext.getBean(RestauranteRepository.class);

        for (Restaurante r: repository.listar()) {
            System.out.printf("%d, %s - %s \n", r.getId(), r.getNome(), r.getCozinha().getNome() );
        }
    }
}
