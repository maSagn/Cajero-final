
package com.cajero.Cajero.Service;

import com.cajero.Cajero.DAO.IRepositoryCajero;
import com.cajero.Cajero.JPA.Cajero;
import com.cajero.Cajero.JPA.Result;
import jakarta.transaction.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceCajero {
    
    @Autowired
    private IRepositoryCajero iRepositoryCajero;
    
    public Result ObtenerDatos() {
        
        Result result = new Result();
        
        try { 
            double totalEfectivo = iRepositoryCajero.getTotalEfectivo();
            result.montoInicial = totalEfectivo;
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
    
    @Transactional
    public Result Retirar(double monto) {
        
        Result result = new Result();
        
        try {
            double montoSolicitado = monto;
            double totalEfectivo = iRepositoryCajero.getTotalEfectivo();
            result.montoInicial = totalEfectivo;
            
            //Obtener las denominaciones
            List<Cajero> lista = iRepositoryCajero.getDenominacionesDesc();
            
            //Creamos un map para guardar la denominacion y el valor (es decir, cuantos billetes debemos usar}
                                                //Mantiene el orden en que se agregan los elementos
            Map<Double, Integer> resultado = new LinkedHashMap<>();
         //Denominacion, Cantidad usada
         //500, 3
            
            
            //For each para el map (hacer desgloce)
            for (Cajero cajero : lista) {
                
                //Verificar si ya se cubtio todo el monto
                if (monto <= 0) {
                    break;
                }
                
                //Obtenemos el billete/moneda de mas alta denominacion segun el monto
                //Cuantos billetes/monedas de la denominacion actual caben en el monto restante
                //Ej: Monto = 950, denominacion = 200 -> 950/200 = 4.75 -> casteo a int - > 4
                int maxDenominacion = (int) (monto / cajero.getDenominacion());
                
                //Numero de billetes/monedas que el cajero va a entregar de esa denominacion
                                    //Lo que necesito    //Lo que hay
                int aUsar = Math.min(maxDenominacion, cajero.getCantidad());
                //Math.min devuelve el valor mas pequeño de dos argumentos
                
                if (aUsar > 0) {
                    //Agregamos al mapa el desgloce de billetes
                    resultado.put(cajero.getDenominacion(), aUsar);
                    
                    //Restamos la cantidad de billetes a usar al monto
                             //Numero de billetes a usar * denominacion. Ej 4*200 = 800
                    monto -= aUsar * cajero.getDenominacion();
                }
            }
            
            //Validacion para retiros imposibles (ej: tengo dos monedas de dos pesos y quiero sacar 3 pesos
            //Comprueba si aun queda dinero por cubrir despues de formar el retiro con todas las denominaciones disponibles
            //Si monto > 0 significa que no fue posible entregar exactamente el monto con las denominaciones que hay
            if (monto > 0) {
                result.correct = false;
                result.montoFinal = result.montoInicial;
                result.errorMessage = "No se puede completar el monto solicitado con las denominaciones disponibles.";
                return result;
            }
            
            System.out.println(resultado);
            
            //Recorremos el map "resultado"
            //Resultado tiene pares CLAVE - VALOR: <denominacion - cantidad a usar>
            //Entry.set devuelve cada par
            for (Map.Entry<Double, Integer> entry : resultado.entrySet()) {
                double denominacion = entry.getKey(); //Obtenemos la clave
                int usados = entry.getValue(); //Obtenemos el valor
                
                //Obtenemos el registro
                Cajero cajero = iRepositoryCajero.findByDenominacion(denominacion);
                
                //Restamos la cantidad usada
                int nuevaCantidad = cajero.getCantidad() - usados;
                
                //Guardamos la nueva cantidad en la BD
                cajero.setCantidad(nuevaCantidad);
                iRepositoryCajero.save(cajero);
            }
            
            result.desglose = resultado;
            result.montoFinal = result.montoInicial - montoSolicitado;
            result.correct = true;
            
            imprimirLog(resultado, montoSolicitado, result.montoInicial, result.montoFinal);
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
    
    public void imprimirLog(Map<Double, Integer> desgloce, 
            double montoSolicitado, 
            double montoInicial, 
            double montoFinal) {
        
        System.out.println("****************************************");
        System.out.println("            DETALLE DE RETIRO           ");
        System.out.println("****************************************");
        
        System.out.println("Monto solicitado: " + montoSolicitado);
        System.out.println("Monto inicial en cajero: " + montoInicial);
        
        for (Map.Entry<Double, Integer> e : desgloce.entrySet()) {
            System.out.println("Denominacion: " + e.getKey() + "    Cantidad usada: " + e.getValue());
        }
        
        System.out.println("Monto final en el cajero: " + montoFinal);
        System.out.println("----------------------------------------");
        
        
    }
    
}
