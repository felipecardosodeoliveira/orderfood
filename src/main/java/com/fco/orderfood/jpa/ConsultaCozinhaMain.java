package com.fco.orderfood.jpa;

import com.fco.orderfood.OrderfoodApplication;
import com.fco.orderfood.domain.model.Cozinha;
import com.fco.orderfood.repositories.CozinhaRepository;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContext;

import java.util.List;

public class ConsultaCozinhaMain {

    public static void main(String[] args) {
       ApplicationContext applicationContext = new SpringApplicationBuilder(OrderfoodApplication.class)
               .web(WebApplicationType.NONE)
               .run(args);

        CozinhaRepository cadastroCozinha = applicationContext.getBean(CozinhaRepository.class);

       Cozinha c1 = cadastroCozinha.buscarPorId(1L);
       c1.setNome("Doces sirios");
       cadastroCozinha.alterar(c1, c1.getId());

       List<Cozinha> cozinhas = cadastroCozinha.listar();
       for (Cozinha c: cozinhas) {
          System.out.printf("%d - %s \n", c.getId(),  c.getNome());
       }

        Cozinha c2 = cadastroCozinha.buscarPorId(2L);
        if (c2 != null) {
            cadastroCozinha.remover(c2);

            for (Cozinha c: cadastroCozinha.listar()) {
                System.out.printf("%d - %s \n", c.getId(), c.getNome());
            }
        }

    }
}
