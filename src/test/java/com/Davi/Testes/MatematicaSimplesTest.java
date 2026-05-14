package com.Davi.Testes;

import org.junit.jupiter.api.*;

@DisplayName("Testes de Matemática Operação Simples")
public class MatematicaSimplesTest {

    MatematicaSimples math;

    @BeforeAll
    static void setup(){
        System.out.println("Escrevendo antes do método");
    }

    @AfterAll
    static void down(){
        System.out.println("Escrevendo depois do método");
    }

    @BeforeEach
    void beforeEachMethod(){
        math = new MatematicaSimples();
        System.out.println("Escrevendo o método antes da linha");
    }

    @AfterEach
    void afterEachMethod(){
        math = new MatematicaSimples();
        System.out.println("Escrevendo o método depois   da linha");
    }
}
