
package com.cajero.Cajero.DAO;

import com.cajero.Cajero.JPA.Cajero;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IRepositoryCajero extends JpaRepository<Cajero, Integer> {
    
    //Obtener el total de efectivo
    @Query("SELECT SUM(c.Cantidad * c.denominacion) FROM Cajero c")
    Double getTotalEfectivo();
    
    //Obtener las denominaciones
    @Query("SELECT c FROM Cajero c WHERE c.Cantidad != 0 ORDER BY c.denominacion DESC")
    List<Cajero> getDenominacionesDesc();
    
    //Obtener registros por denominacion
    Cajero findByDenominacion(double denominacion);
}
