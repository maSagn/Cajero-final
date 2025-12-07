
package com.cajero.Cajero.JPA;

import java.util.List;
import java.util.Map;

public class Result {
    
    public boolean correct;
    public String errorMessage;
    public Exception ex;
    public Object object;
    public List<Object> objects;
    
    public Map<Double, Integer> desglose;
    public double montoInicial;
    public double montoFinal;
    
}
