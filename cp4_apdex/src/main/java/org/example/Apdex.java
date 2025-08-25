// Eduardo Guilherme Dias - RM 557886
package org.example;

public class Apdex {

    public double calculaApdex(double sa, double to, double am){
        return (sa + (to/2)) / am;
    }
}