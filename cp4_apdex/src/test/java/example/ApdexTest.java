// Eduardo Guilherme Dias - RM 557886
package example;


import org.example.Apdex;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.Test;

public class ApdexTest {

    private Apdex apdex;
    private static int amostras;

    @BeforeAll
    public static void totalAmostras(){
        amostras = 557886; //rm
    }

    @BeforeEach
    public void arrange(){
        this.apdex = new Apdex();
    }


    @Test
    public void calculaApdexExcelente(){ //0,94 -1
        //act
        double score = apdex.calculaApdex(557886, 0, amostras);
        //assert
        Assertions.assertEquals(1, score, 0.01);
    }

    @Test
    public void calculaApdexBom(){ // 0,85 - 0,93
        //act
        double score = apdex.calculaApdex(450000, 107886, amostras);
        //assert
        Assertions.assertEquals(0.90, score, 0.01);
    }

    @Test
    public void calculaApdexRazoavel(){ // 0,70 - 0,84
        //act
        double score = apdex.calculaApdex(350000, 207886, amostras);
        //assert
        Assertions.assertEquals(0.81, score, 0.01);
    }

    @Test
    public void calculaApdexRuim(){ // 0,50 - 0,69
        //act
        double score = apdex.calculaApdex(200000, 300000, amostras); //frustradas: 57.886
        //assert
        Assertions.assertEquals(0.62, score, 0.01);
    }

    @Test
    public void calculaApdexInaceitavel(){ // 0,0, - 0,49
        //act
        double score = apdex.calculaApdex(57886, 100000, amostras); //frustradas: 400.000
        //assert
        Assertions.assertEquals(0.19, score, 0.01);
    }

}