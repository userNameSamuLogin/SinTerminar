package repositorio;
import model.*;

import java.util.List;
import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileNotFoundException;


public class LecturaArchivo{
    public List<Venta> leerArchivo() {
        List<Venta> listaVentas = new ArrayList<Venta>();

    File sFile = new File("ventas.txt");

    try {
        FileReader sFileReader = new FileReader(sFile);
        BufferedReader buffer = new BufferedReader(sFileReader);
        buffer.readLine();
        String linea = "";

        while ((linea = buffer.readLine()) != null) {
            String[] posicion = linea.split(";");

            Venta venta = new Venta();
            Producto producto = new Producto();

            producto.setNombre(posicion[2].trim());
            producto.setCategoria(posicion[3].trim());

            TipoVenta tipo = TipoVenta.valueOf(posicion[1].trim().toUpperCase());

            venta.setIdVenta(Integer.parseInt(posicion[0].trim()));
            venta.setTipoVenta(tipo);
            venta.setProdcuto(producto);
            venta.setCantidad(Integer.parseInt(posicion[4].trim()));
            venta.setPrecioUnitario(Double.parseDouble(posicion[5].trim()));
            venta.setCostoUnitario(Double.parseDouble(posicion[6].trim()));
            venta.setVendedor(posicion[7].trim());
            venta.setZona(posicion[8].trim());

            listaVentas.add(venta);

        }
    }catch (IOException e) {
        System.out.println("Error de mensaje");
    }
    return listaVentas;
    
    }
}