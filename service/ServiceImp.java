package service;

import model.*;
import java.util.List;

public class ServiceImp implements ServiceConsultasBasicas, RentabilidadClasificacionDeVentas {
    
    private List<Venta> listaVentas;

    public ServiceImp(List<Venta> venta){
        this.listaVentas = venta;
    }

    @Override
    public void mostrarTodasLasVentas() {
        listaVentas.stream()
        .forEach( m -> System.out.println(m));
    }

    @Override
    public void mostrarNombresProductos() {
        listaVentas.stream()
        .map( n -> n.getProducto().getNombre())
        .forEach(nombre -> System.out.println(nombre));;
    }


    //Mostrar las ventas cuyo importe bruto sea superior a $500.000.
    @Override
    public void ventasSuperenQuinMil() {
        listaVentas.stream()
        .filter( t -> (t.getCantidad() * t.getPrecioUnitario()) > 500000)
        .forEach(t -> System.out.println(t));
    }

    //Mostrar las ventas cuya ganancia sea superior a $200.000.
    public void ventasGananciasSuperenDoscMil() {
        listaVentas.stream()
        .filter(ganancia -> (ganancia.getPrecioUnitario() - ganancia.getCostoUnitario()) > 200000)
        .forEach(ganancia -> System.out.println(ganancia));

    }

    //Obtener una lista con todos los productos en mayúscula.
    @Override
    public void productosEnMayusculas() {
        listaVentas.stream()
        .map(n -> n.getProducto().getNombre().toUpperCase())
        .forEach( n -> System.out.println(n));
    }


    ///////////////////////////////////////////////////////////////////////////////////////
    /// parte 2
    @Override
    public void mostrarVentasRiesgosas() {

    }


}
