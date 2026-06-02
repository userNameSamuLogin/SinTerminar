package model;

public class Venta{
    private int idVenta;
    private TipoVenta tipoVenta;
    private Producto producto;
    private String categoria;
    private int cantidad;
    private double precioUnitario;
    private double costoUnitario;
    private String vendedor;
    private String zona;


    public Venta(int idVenta, TipoVenta tipoVenta, Producto producto, String categoria, int cantidad,
        double precioUnitario, double costoUnitario, String vendedor, String zona
    ) {
        this.idVenta = idVenta;
        this.tipoVenta = tipoVenta;
        this.producto = producto;
        this.categoria = categoria;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.costoUnitario = costoUnitario;
        this.vendedor = vendedor;
        this.zona = zona;
    }


    public Venta(){}
    public String toString() {
        return "idVenta: " + idVenta + " | tipo venta: " + tipoVenta +
        " |producto: " + producto + " |categoria: " + categoria +
        " | cantidad: " + cantidad + " | precio unitario: " + precioUnitario +
        " | costo unitario: " + costoUnitario + 
        " | vendedor: " + vendedor + " | zona: " + zona;
    }


    public int getIdVenta() {
        return idVenta;
    }
    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }
    public TipoVenta getTipoVenta() {
        return tipoVenta;
    }
    public void setTipoVenta(TipoVenta tipoVenta) {
        this.tipoVenta = tipoVenta;
    }
    public Producto getProducto() {
        return producto;
    }
    public void setProdcuto(Producto producto) {
        this.producto = producto;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario()  {
        return precioUnitario;
    }
    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getCostoUnitario()  {
        return costoUnitario;
    }
    public void setCostoUnitario(double costoUnitario) {
        this.costoUnitario = costoUnitario;
    }

    public String getVendedor() {
        return vendedor;
    }
    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }
    public String getZona() {
        return zona;
    }
    public void setZona(String zona) {
        this.zona = zona;
    }

}