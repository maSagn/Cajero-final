
package com.cajero.Cajero.ML;

import java.util.List;
import java.util.Map;

public class Result <T> {
    
    public boolean correct;
    public String errorMessage;
    public Exception ex;
    public T object;
    public List<T> objects;
    
    public Map<Double, Integer> desglose;
    public double montoInicial;
    public double montoFinal;
    
}
